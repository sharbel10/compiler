import ast.ASTNode;
import gen.AntlrProjectLexer;
import gen.AntlrProjectParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import symboltable.AstViewFactory;
import symboltable.ComponentFileSaver;
import symboltable.NodesView;
import symboltable.SymbolTable;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    // إدخال افتراضي
    private static final String DEFAULT_INPUT =
            "C:\\Users\\Sharbel\\Desktop\\comp\\Compiler_Final\\compiler\\output\\product_details.ts";

    // مجلد الإخراج
    private static final Path GEN_DIR =
            Paths.get("C:\\Users\\Sharbel\\Desktop\\comp\\Compiler_Final\\compiler\\generated");

    // تحكّم
    private static final boolean PRINT_AST   = false; // طباعة الـ AST
    private static final boolean GENERATE_TS = true;  // توليد ملفات nodes
    private static final String  SKIP_DIR_MARKER = "semantic failed"; // تجاهل أي مسار يحتوي هالعبارة

    // 🔧 نمط التشغيل:
    // STRICT=true  → سلوك صارم (لا توليد عند أي Syntax/Semantic)
    // STRICT=false → لو Syntax errors: جرّب Fallback من السورس لتوليد NodesView (بدون SymbolTable)
    private static final boolean STRICT = false;

    public static void main(String[] args) {
        try {
            Path inputPath = (args != null && args.length > 0)
                    ? Paths.get(args[0])
                    : Paths.get(DEFAULT_INPUT);

            if (!Files.exists(inputPath)) {
                System.err.println("Input path does not exist: " + inputPath.toAbsolutePath());
                return;
            }

            List<Path> filesToRun;
            if (Files.isDirectory(inputPath)) {
                try (Stream<Path> s = Files.walk(inputPath)) {
                    filesToRun = s.filter(p -> !Files.isDirectory(p) && p.toString().endsWith(".ts"))
                            .sorted(Comparator.naturalOrder())
                            .collect(Collectors.toList());
                }
            } else {
                if (!inputPath.toString().endsWith(".ts")) {
                    System.err.println("Provided file is not a .ts file: " + inputPath);
                    return;
                }
                filesToRun = List.of(inputPath);
            }

            int totalFiles = 0;
            int filesWithSyntaxErrors = 0;
            int filesWithSemanticErrors = 0;
            int totalSyntaxErrors = 0;
            int totalSemanticErrors = 0;
            int filesGenerated = 0;

            for (Path tsFile : filesToRun) {
                if (tsFile.toString().toLowerCase().contains(SKIP_DIR_MARKER)) {
                    System.out.println(">> Skipping (path marked as semantic failed): " + tsFile);
                    continue;
                }

                totalFiles++;
                String code = Files.readString(tsFile, StandardCharsets.UTF_8);

                System.out.println("\n=== File: " + tsFile.getFileName() + " ===");

// Lex + Parse
                CharStream cs = CharStreams.fromString(code);
                AntlrProjectLexer lexer = new AntlrProjectLexer(cs);

                lexer.removeErrorListeners();

                CommonTokenStream tokens = new CommonTokenStream(lexer);
                AntlrProjectParser parser = new AntlrProjectParser(tokens);

                parser.removeErrorListeners();


                ParseTree tree = parser.program();

// 1) Syntax check
                int syntaxErrs = parser.getNumberOfSyntaxErrors();
                if (syntaxErrs > 0) {
                    filesWithSyntaxErrors++;
                    totalSyntaxErrors += syntaxErrs;
                    System.err.println(">> Syntax errors: " + syntaxErrs + " -> TRY FALLBACK (but still build SymbolTable)");

                    // 👇 نبني SymbolTable حتى مع أخطاء السينتاكس
                    try {
                        MyCustomVisitor v = new MyCustomVisitor();

                        // 🌟 سقيع سريع من السورس نفسه قبل الزيارة (properties/methods/template refs)
                        seedSymbolsFromRawSource(code, v.getSymbolTable());

                        v.visit(tree); // قد يحتوي ErrorNodes — ما في مشكلة
                        SymbolTable st = v.getSymbolTable();

                        System.out.println("Final Symbol Table:");
                        System.out.println(st);
                    } catch (Throwable t) {
                        System.out.println("Final Symbol Table:");
                        System.out.println("(unavailable: visitor crashed due to heavy syntax errors)");
                    }

                    // 👇 التوليد عبر fallback
                    boolean generated = tryFallbackNodesFromSource(code, tsFile.getFileName().toString());
                    if (generated) filesGenerated++;

                    // ⚠️ مهم: ما نطبع Symbol Table مرّة ثانية لاحقاً
                    continue;

                }


                // 2) Visitor -> AST
                MyCustomVisitor v = new MyCustomVisitor();
                ASTNode root = v.visit(tree);

                // 3) فحص Semantic
                SymbolTable st = v.getSymbolTable();
                var semErrors = st.getSemanticErrors();

                if (!semErrors.isEmpty()) {
                    filesWithSemanticErrors++;
                    totalSemanticErrors += semErrors.size();
                    System.err.println("Semantic Errors:");
                    System.err.println("------------------------------------------------------------");
                    System.err.printf("%-10s | %-40s | %-20s%n", "Location", "Message", "Name");
                    System.err.println("------------------------------------------------------------");
                    for (SymbolTable.SemanticError e : semErrors) {
                        String msg = e.getMessage();
                        if (msg.length() > 40) msg = msg.substring(0, 37) + "...";
                        System.err.printf("%-10s | %-40s | %-20s%n",
                                e.getLocation(), msg, (e.getRelatedName() != null ? e.getRelatedName() : "-"));
                    }
                    System.err.println(">> Semantic errors found -> SKIP generation");
                    continue; // لا نولّد
                } else {
                    System.out.println("No semantic errors detected.");
                }

                System.out.println("Final Symbol Table:");
                System.out.println(st);

                if (PRINT_AST) {
                    System.out.println("\n=== AST (Indented) ===");
                    symboltable.AstPrinter.printIndented(root);
                }

                // 4) توليد فقط إذا ما في Syntax ولا Semantic
                if (GENERATE_TS) {
                    var view = AstViewFactory.fromAst(root, AstViewFactory.Mode.NODES);
                    ComponentFileSaver.save(view, GEN_DIR);
                    filesGenerated++;

                    if (view instanceof NodesView nv) {
                        Map<String, String> files = nv.renderAllFiles(); // فقط للأسماء
                        System.out.println("Generated files:");
                        for (String name : files.keySet()) {
                            System.out.println(" - " + GEN_DIR.resolve(name).toAbsolutePath());
                        }
                    } else {
                        System.out.println("Generated file:");
                        System.out.println(" - " + GEN_DIR.resolve(view.suggestedFileName()).toAbsolutePath());
                    }
                }
            }

            // ملخص
            System.out.println("\n================ SUMMARY ================");
            System.out.println("Files scanned            : " + totalFiles);
            System.out.println("Files with SYNTAX errors : " + filesWithSyntaxErrors + " (total issues: " + totalSyntaxErrors + ")");
            System.out.println("Files with SEMANTIC errs : " + filesWithSemanticErrors + " (total issues: " + totalSemanticErrors + ")");
            System.out.println("Files generated          : " + filesGenerated);
            System.out.println("Output dir               : " + GEN_DIR.toAbsolutePath());
            System.out.println("=========================================");

        } catch (IOException ex) {
            ex.printStackTrace();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Fallback: إذا الـ parser طلع Syntax errors، جرّب نولّد NodesView من السورس مباشرة (Regex)
     * - نلقط selector و template من @Component(...)
     * - إذا لقيناهم: نولّد Descriptor يدوي ونستعمل AstViewFactory.fromDescriptor(..., NODES)
     * - يرجّع true إذا تولّد، false إذا فشل
     */
    private static boolean tryFallbackNodesFromSource(String code, String fileName) {
        String selector = null;
        String template = null;

        // ابحث عن @Component({...})
        // selector: '...'
        Matcher mSel = Pattern.compile("selector\\s*:\\s*(['\"])(.*?)\\1").matcher(code);
        if (mSel.find()) {
            selector = mSel.group(2);
        }
        // template: `...`
        Matcher mTpl = Pattern.compile("template\\s*:\\s*`([\\s\\S]*?)`").matcher(code);
        if (mTpl.find()) {
            template = "`" + mTpl.group(1) + "`";
        }

        if (template == null && selector == null) {
            System.err.println(">> Fallback failed: no selector/template found in source");
            return false;
        }

        // بنينا Descriptor يدوي
        symboltable.AstExtractor.Descriptor d = new symboltable.AstExtractor.Descriptor();
        d.selector = selector != null ? selector : "app-nodes";
        d.template = template != null ? template : "`<div>no template found</div>`";
        d.className = inferClassNameFromFile(fileName);

        try {
            var view = symboltable.AstViewFactory.fromDescriptor(d, symboltable.AstViewFactory.Mode.NODES);
            symboltable.ComponentFileSaver.save(view, GEN_DIR);
            System.out.println(">> Fallback generation (no AST) succeeded.");
            if (view instanceof NodesView nv) {
                Map<String, String> files = nv.renderAllFiles();
                System.out.println("Generated files (fallback):");
                for (String name : files.keySet()) {
                    System.out.println(" - " + GEN_DIR.resolve(name).toAbsolutePath());
                }
            }
            System.out.println("Final Symbol Table:");
            System.out.println("(unavailable due to syntax errors during parsing)");
            return true;
        } catch (Exception e) {
            System.err.println(">> Fallback failed with exception:");
            e.printStackTrace();
            return false;
        }
    }

    private static String inferClassNameFromFile(String fileName) {
        if (fileName == null) return "GeneratedNodes";
        String base = fileName.replaceAll("\\.ts$", "");
        // CamelCase
        String[] parts = base.split("[^A-Za-z0-9]+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) if (!p.isBlank()) {
            sb.append(Character.toUpperCase(p.charAt(0)));
            if (p.length() > 1) sb.append(p.substring(1));
        }
        if (sb.length() == 0) sb.append("GeneratedNodes");
        return sb.toString();
    }
    private static void seedSymbolsFromRawSource(String code, SymbolTable st) {
        if (st == null || code == null) return;

        // 1) خواص بشكل: name = ... ;
        java.util.regex.Matcher mProp = java.util.regex.Pattern.compile(
                "(?m)^\\s*([A-Za-z_][A-Za-z0-9_]*)\\s*(?::[^=;]+)?=([^;]+);"
        ).matcher(code);
        while (mProp.find()) {
            String name = mProp.group(1);
            String rhs  = mProp.group(2);
            if (st.lookup(name) == null) {
                String type = inferTypeFromRhs(rhs);
                st.addSymbol(name, new SymbolTable.Symbol(name, type, rhs));
            }
        }

        // 2) ميثودات: fnName(...) {  (return type اختياري)
        java.util.regex.Matcher mMeth = java.util.regex.Pattern.compile(
                "(?s)\\b(?!if\\b|for\\b|while\\b|switch\\b|catch\\b|try\\b|do\\b|return\\b|else\\b|new\\b|throw\\b|get\\b|set\\b|constructor\\b)"+
                        "([A-Za-z_][A-Za-z0-9_]*)\\s*\\([^\\)]*\\)\\s*(?::[^\\{]+)?\\{"
        ).matcher(code);
        while (mMeth.find()) {
            String name = mMeth.group(1);
            if (!"class".equals(name) && st.lookup(name) == null) {
                st.addSymbol(name, new SymbolTable.Symbol(name, "function", null));
            }
        }

        // 3) متغيّرات من التمبليت: {{ var }} و *ngFor="let x of items" و (click)="fn(...)"
        String tpl = extractTemplateLiteral(code); // تحت
        if (tpl != null) {
            // {{ id }} أو {{ obj.prop }}
            java.util.regex.Matcher mInterp = java.util.regex.Pattern
                    .compile("\\{\\{\\s*([A-Za-z_][A-Za-z0-9_\\.]*?)\\s*\\}\\}")
                    .matcher(tpl);
            while (mInterp.find()) {
                String expr = mInterp.group(1);
                String root = expr.contains(".") ? expr.substring(0, expr.indexOf('.')) : expr;
                if (st.lookup(root) == null) {
                    st.addSymbol(root, new SymbolTable.Symbol(root, "unknown", null));
                }
            }

            // *ngFor .. let x of items
            java.util.regex.Matcher mOf = java.util.regex.Pattern
                    .compile("\\*ngFor[^>]*\\bof\\s+([A-Za-z_][A-Za-z0-9_]*)", java.util.regex.Pattern.DOTALL)
                    .matcher(tpl);
            while (mOf.find()) {
                String coll = mOf.group(1);
                if (st.lookup(coll) == null) {
                    st.addSymbol(coll, new SymbolTable.Symbol(coll, "unknown", null));
                }
            }

            // (click)="fn(...)"
            java.util.regex.Matcher mClick = java.util.regex.Pattern
                    .compile("\\(click\\)\\s*=\\s*([\"'])(.*?)\\1").matcher(tpl);
            while (mClick.find()) {
                String raw = mClick.group(2).replaceAll("\\s+","");
                int idx = raw.indexOf('(');
                String fn = (idx>=0) ? raw.substring(0, idx) : raw;
                if (fn.startsWith("this.")) fn = fn.substring(5);
                if (!fn.isEmpty() && st.lookup(fn) == null) {
                    st.addSymbol(fn, new SymbolTable.Symbol(fn, "function", null));
                }
            }
        }
    }

    private static String extractTemplateLiteral(String code) {
        if (code == null) return null;
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("template\\s*:\\s*`([\\s\\S]*?)`")
                .matcher(code);
        return m.find() ? m.group(1) : null;
    }

    private static String inferTypeFromRhs(String rhs) {
        if (rhs == null) return "unknown";
        String s = rhs.trim();
        if (s.equals("true") || s.equals("false")) return "boolean";
        if (s.matches("\\d+(\\.\\d+)?")) return "number";
        if ((s.startsWith("'") && s.endsWith("'")) || (s.startsWith("\"") && s.endsWith("\""))) return "string";
        if (s.equals("null")) return "null";
        if (s.equals("undefined")) return "undefined";
        return "unknown";
    }

}

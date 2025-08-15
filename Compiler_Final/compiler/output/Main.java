import ast.ASTNode;
import gen.AntlrProjectLexer;
import gen.AntlrProjectParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import symboltable.SymbolTable;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    // مجلد افتراضي حسب مشروعك (من لقطة الشاشة)
    private static final String DEFAULT_DIR = "Compiler_Final/compiler/output/semantic_failed";

    // اطبع الـ AST؟ (اختياري لأنه طويل)
    private static final boolean PRINT_AST = false;

    public static void main(String[] args) {
        try {
            Path inputPath;
            if (args != null && args.length > 0) {
                inputPath = Paths.get(args[0]);
            } else {
                inputPath = Paths.get(DEFAULT_DIR);
            }

            if (!Files.exists(inputPath)) {
                System.err.println("Input path does not exist: " + inputPath.toAbsolutePath());
                return;
            }

            List<Path> filesToRun = new ArrayList<>();

            if (Files.isDirectory(inputPath)) {
                // اجمع كل ملفات .ts داخل المجلد (recursive)
                try (Stream<Path> s = Files.walk(inputPath)) {
                    filesToRun = s.filter(p -> !Files.isDirectory(p) && p.toString().endsWith(".ts"))
                            .sorted(Comparator.naturalOrder())
                            .collect(Collectors.toList());
                }
            } else {
                // مسار ملف واحد
                if (inputPath.toString().endsWith(".ts")) {
                    filesToRun.add(inputPath);
                } else {
                    System.err.println("Provided file is not a .ts file: " + inputPath);
                    return;
                }
            }

            if (filesToRun.isEmpty()) {
                System.out.println("No .ts files found under: " + inputPath.toAbsolutePath());
                return;
            }

            int totalFiles = 0;
            int filesWithErrors = 0;
            int totalErrors = 0;

            for (Path tsFile : filesToRun) {
                totalFiles++;
                String rel = inputPath.toAbsolutePath().normalize().toString();
                String displayName = tsFile.toAbsolutePath().normalize().toString();
                if (displayName.startsWith(rel)) {
                    displayName = displayName.substring(rel.length()).replaceFirst("^[\\\\/]", "");
                }

                String code = Files.readString(tsFile, StandardCharsets.UTF_8);

                // Lexing
                CharStream charStream = CharStreams.fromString(code);
                AntlrProjectLexer lexer = new AntlrProjectLexer(charStream);
                CommonTokenStream tokens = new CommonTokenStream(lexer);

                // Parsing
                AntlrProjectParser parser = new AntlrProjectParser(tokens);
                parser.removeErrorListeners(); // نكتفي بالأخطاء السيمانتيك
                ParseTree tree = parser.program();

                // Visiting
                MyCustomVisitor visitor = new MyCustomVisitor();
                ASTNode result = visitor.visit(tree);

                // Semantic errors
                SymbolTable table = visitor.getSymbolTable();
                var semErrors = table.getSemanticErrors();

                System.out.println("\n=== File: " + displayName + " ===");
                if (!semErrors.isEmpty()) {
                    filesWithErrors++;
                    totalErrors += semErrors.size();

                    System.err.println("Semantic Errors:");
                    System.err.println("------------------------------------------------------------");
                    System.err.printf("%-10s | %-40s | %-20s%n", "Location", "Message", "Name");
                    System.err.println("------------------------------------------------------------");
                    for (SymbolTable.SemanticError e : semErrors) {
                        String name = (e.getRelatedName() != null) ? e.getRelatedName() : "-";
                        // قص الرسالة الطويلة شوي إذا حبيّت
                        String msg = e.getMessage();
                        if (msg.length() > 40) msg = msg.substring(0, 37) + "...";
                        System.err.printf("%-10s | %-40s | %-20s%n",
                                e.getLocation(), msg, name);
                    }
                } else {
                    System.out.println("No semantic errors detected.");
                }

                // اطبع الـ Symbol Table (مفيد للتشخيص)
                System.out.println("Final Symbol Table:");
                System.out.println(table);

                if (PRINT_AST) {
                    System.out.println("AST Result: " + result);
                }
            }

            // ملخص نهائي
            System.out.println("\n================ SUMMARY ================");
            System.out.println("Files scanned     : " + totalFiles);
            System.out.println("Files with errors : " + filesWithErrors);
            System.out.println("Total sem. errors : " + totalErrors);
            System.out.println("=========================================");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

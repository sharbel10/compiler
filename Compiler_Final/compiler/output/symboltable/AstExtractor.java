package symboltable;

import ast.ASTNode;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.*;

/**
 * يستخرج Descriptor من الـ AST:
 * - Imports / Component / Class / Properties / Methods
 * - مسح template لالتقاط المتغيرات/الدوال ومحلّيات *ngFor والـ refs (#)
 */
public final class AstExtractor {

    // ===== DTOs =====
    public static final class ImportRec { public String imported; public String source; }
    public static final class Prop      { public String name; public String type; public String value; }
    public static final class Meth      { public String name; public List<String> params = new ArrayList<>(); }

    public static final class Descriptor {
        public String selector;
        public boolean standalone = true;
        public String template;             // raw template literal إذا موجود
        public String className;
        public final List<String> ngImports = new ArrayList<>();     // CommonModule / FormsModule
        public final List<ImportRec> imports = new ArrayList<>();
        public final List<Prop> props = new ArrayList<>();
        public final List<Meth> methods = new ArrayList<>();

        // مستخرج من الـ template:
        public final Set<String> templateVars      = new HashSet<>(); // {{ var }}
        public final Set<String> templateMethods   = new HashSet<>(); // doSomething(...)
        public final Set<String> localTemplateVars = new HashSet<>(); // let item of ...
        public final Set<String> neededProps       = new HashSet<>(); // items / selectedFileDataUrl / newProduct ...
        public final Set<String> templateRefs      = new HashSet<>(); // #fileInput
    }

    private AstExtractor() {}

    private static int propAuto = 0;
    private static int methAuto = 0;

    public static Descriptor extract(ASTNode root) {
        Descriptor d = new Descriptor();
        Deque<ASTNode> q = new ArrayDeque<>();
        q.add(root);

        while (!q.isEmpty()) {
            ASTNode n = q.poll();
            String kind = n.getClass().getSimpleName();

            // ===== ImportNode =====
            if (kind.contains("Import")) {
                String imported = firstNonNull(n, true, "getImported", "imported", "name", "id", "identifier");
                String source   = firstNonNull(n, true, "getSource", "source", "path", "from");
                if (imported != null && source != null) {
                    ImportRec ir = new ImportRec();
                    ir.imported = imported;
                    ir.source   = source;
                    d.imports.add(ir);

                    if ("@angular/common".equals(source)  && !d.ngImports.contains("CommonModule")) d.ngImports.add("CommonModule");
                    if ("@angular/forms".equals(source)   && !d.ngImports.contains("FormsModule"))  d.ngImports.add("FormsModule");
                }
            }

            // ===== ComponentNode =====
            if (kind.contains("Component")) {
                String sel = firstNonNull(n, true, "getSelector", "selector", "name", "id");
                if (sel != null) d.selector = sel;

                String st  = firstNonNull(n, true, "isStandalone", "getStandalone", "standalone");
                if (st != null && st.equalsIgnoreCase("false")) d.standalone = false;

                String tpl = firstNonNull(n, false, "getTemplate", "template", "tmpl", "html");
                if (tpl != null && !tpl.isBlank()) d.template = tpl;
            }

            // ===== ClassNode =====
            if (kind.contains("Class") && !kind.contains("Body")) {
                String cn = firstNonNull(n, true, "getName", "name", "className", "id", "identifier");
                if (cn != null) d.className = cn;
            }

            // ===== PropertyNode =====
            if (kind.contains("Property")) {
                Prop p = new Prop();
                p.name  = firstNonNull(n, true,  "getName","name","variableName","varName","propName","propertyName","id","identifier");
                p.type  = firstNonNull(n, true,  "getType","type","varType","dataType","returnType");
                p.value = firstNonNull(n, false, "getValue","value","initialValue","defaultValue","literal","val");

                if (p.name == null || p.name.isBlank()) p.name = "prop" + (++propAuto);
                if (p.type == null) p.type = "any";
                d.props.add(p);
            }

            // ===== MethodNode (ليس MethodCall) =====
            if (kind.equals("MethodNode") || (kind.contains("Method") && !kind.contains("Call"))) {
                Meth m = new Meth();
                m.name = firstNonNull(n, true, "getName","name","methodName","id","identifier");
                if (m.name == null || m.name.isBlank()) m.name = "method" + (++methAuto);

                Object params = firstNonNullObj(n, "getParameters","parameters","parameterList","params","args","arguments");
                if (params instanceof List<?> list) {
                    for (Object o : list) {
                        String pn = firstNonNull(o, true, "getName","name","id","identifier","paramName");
                        if (pn == null) {
                            String s = String.valueOf(o);
                            pn = s.replaceAll("^\\s*([A-Za-z_][A-Za-z0-9_]*).*$", "$1");
                        }
                        if (pn != null && !pn.isBlank()) m.params.add(pn);
                    }
                }
                d.methods.add(m);
            }

            for (ASTNode c : children(n)) q.add(c);
        }

        // ===== scan template =====
        if (d.template != null && !d.template.isBlank()) {
            String raw = d.template;
            if (raw.startsWith("`") && raw.endsWith("`")) raw = raw.substring(1, raw.length() - 1);

            // {{ var }}
            var mInterp = java.util.regex.Pattern.compile("\\{\\{\\s*([A-Za-z_][A-Za-z0-9_]*)\\b").matcher(raw);
            while (mInterp.find()) d.templateVars.add(mInterp.group(1));

            // attributes (Angular only)
            var mAttr = java.util.regex.Pattern
                    .compile("([:\\w\\-\\[\\]\\(\\)\\*]+)\\s*=\\s*([\"'])(.*?)\\2", java.util.regex.Pattern.DOTALL)
                    .matcher(raw);
            while (mAttr.find()) {
                String attr = mAttr.group(1);
                String expr = mAttr.group(3);
                boolean isAngularAttr = attr.startsWith("(") || attr.startsWith("[") || attr.startsWith("*");
                if (!isAngularAttr) continue;

                // *ngFor="let item of items"
                if (attr.startsWith("*ngFor")) {
                    var mLet = java.util.regex.Pattern.compile("\\blet\\s+([A-Za-z_]\\w*)").matcher(expr);
                    while (mLet.find()) d.localTemplateVars.add(mLet.group(1));
                    var mOf  = java.util.regex.Pattern.compile("\\bof\\s+([A-Za-z_]\\w*)").matcher(expr);
                    while (mOf.find()) d.neededProps.add(mOf.group(1));
                }

                // المتغيّرات ضمن [prop] أو *attr (ليست دوال)
                if (attr.startsWith("[") || attr.startsWith("*")) {
                    var mIds = java.util.regex.Pattern
                            .compile("\\b([A-Za-z_]\\w*)\\b(?!\\s*\\()")
                            .matcher(expr);
                    while (mIds.find()) {
                        String id = mIds.group(1);
                        if (java.util.List.of("let","of","true","false","null","this").contains(id)) continue;
                        if (d.localTemplateVars.contains(id)) continue;
                        d.neededProps.add(id);
                    }
                }

                // الدوال المستدعاه داخل التعبير (متجاهلاً member calls مثل obj.fn())
                var mCallAny = java.util.regex.Pattern
                        .compile("\\b([A-Za-z_]\\w*)\\s*\\(")
                        .matcher(expr);
                while (mCallAny.find()) {
                    int start = mCallAny.start(1);
                    if (start > 0 && expr.charAt(start - 1) == '.') continue; // fileInput.click()
                    String nm = mCallAny.group(1);
                    if (!java.util.List.of("console","Math","Number","String").contains(nm)) {
                        d.templateMethods.add(nm);
                    }
                }
            }

            // references: #fileInput
            var mRefs = java.util.regex.Pattern.compile("#([A-Za-z_]\\w*)\\b").matcher(raw);
            while (mRefs.find()) d.templateRefs.add(mRefs.group(1));
        }

        return d;
    }

    // ===== reflection helpers =====
    @SuppressWarnings("unchecked")
    private static List<ASTNode> children(ASTNode n) {
        try {
            Method m = n.getClass().getMethod("getChildren");
            Object r = m.invoke(n);
            if (r instanceof List<?>) return (List<ASTNode>) r;
        } catch (Throwable ignore) {}
        return List.of();
    }

    private static String firstNonNull(Object obj, boolean trim, String... candidates) {
        Object v = firstNonNullObj(obj, candidates);
        if (v == null) return null;
        String s = String.valueOf(v);
        return trim ? s.trim() : s;
    }

    private static Object firstNonNullObj(Object obj, String... candidates) {
        for (String name : candidates) {
            try { Method m = obj.getClass().getMethod(name); Object v = m.invoke(obj); if (v != null) return v; } catch (Throwable ignore) {}
            try { Field f = obj.getClass().getDeclaredField(name); f.setAccessible(true); Object v = f.get(obj); if (v != null) return v; } catch (Throwable ignore) {}
        }
        return null;
    }
}

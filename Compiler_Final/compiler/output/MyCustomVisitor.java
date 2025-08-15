import ast.*;
import gen.AntlrProjectParser;
import gen.AntlrProjectParserBaseVisitor;
import org.antlr.v4.runtime.tree.ParseTree;
import symboltable.SymbolTable;

import java.util.ArrayList;
import java.util.List;

public class MyCustomVisitor extends AntlrProjectParserBaseVisitor<ASTNode> {
    private static class PendingClick {
        final String methodName;
        final String loc;
        PendingClick(String methodName, String loc) {
            this.methodName = methodName;
            this.loc = loc;
        }
    }
    // --- تتبّع {{ interpolation }} داخل template literal ---
    private static class PendingInterp {
        final String varName;
        final String loc;
        PendingInterp(String varName, String loc) {
            this.varName = varName;
            this.loc = loc;
        }
    }
    // --- تتبّع حالة كل كومبوننت (per-component) ---
// نجمع متغيرات التمبلت (let ...) من كل الكومبوننتات
    private final java.util.Set<String> allTemplateVars = new java.util.HashSet<>();

    // (لو عندك CompState) أضف حقل لتجميع متغيرات هذا الكومبوننت
    private static class CompState {
        boolean standalone;
        boolean hasCommonModule;
        boolean usedNgIf;
        boolean usedNgFor;
        String selector;
        String loc;
        java.util.Set<String> templateVars = new java.util.HashSet<>(); // 👈 جديد
    }



    private final java.util.Deque<CompState> compStack = new java.util.ArrayDeque<>();

    private final java.util.List<PendingInterp> pendingInterps = new java.util.ArrayList<>();

    private final java.util.List<PendingClick> pendingClicks = new java.util.ArrayList<>();

    // تتبّع استعمال ngIf/ngFor
    private java.util.Set<String> seenSelectors = new java.util.HashSet<>();


    // أعلام لتتبع استخدام ngIf/ngFor
    private boolean usedNgIf = false;
    private boolean usedNgFor = false;

    // لتتبع إذا أي Component standalone فيه CommonModule
    private boolean anyStandaloneWithCommonModule = false;
    private String inferType(Object value) {
        if (value == null) return "undefined";
        String s = value.toString();
        if (s.equals("true") || s.equals("false")) return "boolean";
        if (s.matches("\\d+")) return "number";
        if (s.startsWith("\"") && s.endsWith("\"")) return "string";
        return "unknown";
    }

    private final SymbolTable symbolTable;

    public MyCustomVisitor() {
        this.symbolTable = new SymbolTable();
    }

    private final List<String> errors = new ArrayList<>();
    public List<String> getErrors() { return errors; }
    private void reportError(String msg) { errors.add(msg + "\n" + symbolTable.toString()); }
    public SymbolTable getSymbolTable() { return symbolTable; }

    // ================================
    // Forwarders لمطابقة أسماء البدائل (#labels)
    // ================================
    // programEntry: #ImportStmt | #ComponentDef | #ClassDef | #HtmlPureDef
    @Override public ASTNode visitImportStmt(AntlrProjectParser.ImportStmtContext ctx) {
        return visitImportStatement(ctx.importStatement());
    }
    @Override public ASTNode visitComponentDef(AntlrProjectParser.ComponentDefContext ctx) {
        return visitComponentDefinition(ctx.componentDefinition());
    }
    @Override public ASTNode visitClassDef(AntlrProjectParser.ClassDefContext ctx) {
        return visitClassDefinition(ctx.classDefinition());
    }
    @Override public ASTNode visitHtmlPureDef(AntlrProjectParser.HtmlPureDefContext ctx) {
        return visitPureHtmlDefinition(ctx.pureHtmlDefinition());
    }

    // htmlAndAngularDefinition: #HtmlNgIf | #HtmlNgFor | #HtmlStyle
    @Override public ASTNode visitHtmlNgIf(AntlrProjectParser.HtmlNgIfContext ctx) {
        return visitNgIfDefinition(ctx.ngIfDefinition());
    }
    @Override public ASTNode visitHtmlNgFor(AntlrProjectParser.HtmlNgForContext ctx) {
        return visitNgForDefinition(ctx.ngForDefinition());
    }
    @Override public ASTNode visitHtmlStyle(AntlrProjectParser.HtmlStyleContext ctx) {
        return visitStyleDefinition(ctx.styleDefinition());
    }

    // classBodyEntry: #PropertyDecl | #MethodDecl | #PrintDecl | #StmtDecl
    @Override public ASTNode visitPropertyDecl(AntlrProjectParser.PropertyDeclContext ctx) {
        return visitPropertyDeclaration(ctx.propertyDeclaration());
    }
    @Override public ASTNode visitMethodDecl(AntlrProjectParser.MethodDeclContext ctx) {
        return visitMethodDeclaration(ctx.methodDeclaration());
    }
    @Override public ASTNode visitPrintDecl(AntlrProjectParser.PrintDeclContext ctx) {
        return visitPrintStatment(ctx.printStatment());
    }
    @Override public ASTNode visitStmtDecl(AntlrProjectParser.StmtDeclContext ctx) {
        return visit(ctx.statement());
    }

    // statement: #MethodCallStmt | #ExprStmt | #PrintStmt | #VarDeclStmt
    @Override
    public ASTNode visitMethodCallStmt(AntlrProjectParser.MethodCallStmtContext ctx) {
        ASTNode call = visit(ctx.methodCall());
        if (call == null) {
            String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Invalid method call", loc, "unknown");
            return new StatementNode(new ExpressionNode("invalid_method_call"));
        }
        if (call instanceof MethodCallNode node) {
            String methodName = node.getMethodName();
            if (symbolTable.lookup(methodName) == null) {
                String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
                symbolTable.addSemanticError("Use of undefined method '" + methodName + "'", loc, methodName);
            }
            return new StatementNode(node);
        }
        return new StatementNode(call);
    }

    @Override
    public ASTNode visitExprStmt(AntlrProjectParser.ExprStmtContext ctx) {
        ASTNode expr = visit(ctx.expression());
        return new StatementNode(expr);
    }

    @Override
    public ASTNode visitPrintStmt(AntlrProjectParser.PrintStmtContext ctx) {
        // الـ label يلف القاعدة printStatment (+ ;?)
        ASTNode print = visit(ctx.printStatment());
        return new StatementNode(print);
    }

    @Override
    public ASTNode visitVarDeclStmt(AntlrProjectParser.VarDeclStmtContext ctx) {
        String varName = ctx.variableDeclarationStatement().varName.getText();
        String type;
        if (ctx.variableDeclarationStatement().varType != null) {
            type = ctx.variableDeclarationStatement().varType.getText();
        } else {
            type = inferType(ctx.variableDeclarationStatement().val.getText());
        }
        if (symbolTable.existsInCurrentScope(varName)) {
            String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Duplicate declaration of variable", loc, varName);
            return new StatementNode(new ExpressionNode("duplicate_" + varName));
        }
        symbolTable.addSymbol(varName, new SymbolTable.Symbol(varName, type, ctx.variableDeclarationStatement().val.getText()));
        return new StatementNode(new ExpressionNode(varName + " = " + ctx.variableDeclarationStatement().val.getText()));
    }

    // ======================================
    // قواعد أساسية
    // ======================================
    @Override
    public ASTNode visitImportStatement(AntlrProjectParser.ImportStatementContext ctx) {
        String imported = ctx.ID().getText();
        String source = ctx.STRING() != null ? ctx.STRING().getText() : ctx.CHAR().getText();
        source = source.replaceAll("['\"]", "");
        return new ImportNode(imported, source);
    }

    @Override
    public ASTNode visitComponentDefinition(AntlrProjectParser.ComponentDefinitionContext ctx) {
        // حالة الكومبوننت الحالية
        CompState comp = new CompState();
        comp.loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
        compStack.push(comp);

        String selector = null;
        boolean standalone = false;
        String template = null;
        java.util.List<String> importsIds = new java.util.ArrayList<>();

        if (ctx.componentProp() != null) {
            for (var prop : ctx.componentProp()) {
                if (prop.selectorDefinition() != null) {
                    var sdef = prop.selectorDefinition();
                    if (sdef.STRING() != null) selector = sdef.STRING().getText().replaceAll("['\"]", "");
                    else if (sdef.CHAR() != null) selector = sdef.CHAR().getText().replaceAll("['\"]", "");
                } else if (prop.standaloneDefinition() != null) {
                    var st = prop.standaloneDefinition();
                    if (st.BOOLEAN() != null) standalone = "true".equals(st.BOOLEAN().getText());
                } else if (prop.templateDefinition() != null) {
                    var td = prop.templateDefinition();
                    if (td.TEMPLATE_LITERAL() != null) template = td.TEMPLATE_LITERAL().getText();
                } else if (prop.importsDefinition() != null) {
                    for (var id : prop.importsDefinition().ID()) {
                        importsIds.add(id.getText());
                    }
                }
            }
        }

        // ===== شيكات الميتاداتا الأساسية =====
        if (selector == null) {
            symbolTable.addSemanticError("Missing selector string", comp.loc, "selector");
        } else {
            // Duplicate selector (project-wide)
            if (!seenSelectors.add(selector)) {
                symbolTable.addSemanticError("Duplicate component selector", comp.loc, selector);
            }
        }

        // ===== تعبئة حالة الكومبوننت =====
        comp.selector = selector;
        comp.standalone = standalone;
        comp.hasCommonModule = importsIds.stream().anyMatch("CommonModule"::equals);

        // ===== فحص الـ template كنص: وجود *ngIf/*ngFor =====
        // ===== فحص الـ template كنص: وجود *ngIf/*ngFor + تجميع {{ ... }} =====
        if (template != null) {
            String raw = template;
            if (raw.startsWith("`") && raw.endsWith("`")) {
                raw = raw.substring(1, raw.length() - 1);
            }

            // ===== scan raw template text =====

// a) علّم وجود ngIf/ngFor
            if (raw.contains("*ngIf")) comp.usedNgIf = true;
            if (raw.contains("*ngFor")) comp.usedNgFor = true;

// b) التقط متغيرات *ngFor: let <name> ...
            // ✅ التقط أي let <name> يظهر ضمن *ngFor بغض النظر عن علامات الاقتباس أو تنسيق السطر
            java.util.regex.Pattern pForVar =
                    java.util.regex.Pattern.compile("\\*ngFor[^>]*\\blet\\s+([A-Za-z_][A-Za-z0-9_]*)", java.util.regex.Pattern.DOTALL);
            java.util.regex.Matcher mForVar = pForVar.matcher(raw);
            while (mForVar.find()) {
                String v = mForVar.group(1); // مثل x
                comp.templateVars.add(v);
                allTemplateVars.add(v);
            }


// c) التقط {{ variable }} وخزّن pending
            java.util.regex.Matcher mInterp = java.util.regex.Pattern
                    .compile("\\{\\{\\s*([A-Za-z_][\\w\\.]*)\\s*\\}\\}")
                    .matcher(raw);
            String loc = comp.loc;
            while (mInterp.find()) {
                pendingInterps.add(new PendingInterp(mInterp.group(1), loc));
            }

// d) التقط (click)="method(...)" وخزّن pending
            java.util.regex.Matcher mClick = java.util.regex.Pattern
                    .compile("\\(click\\)\\s*=\\s*([\"'])(.*?)\\1")
                    .matcher(raw);
            while (mClick.find()) {
                String expr = mClick.group(2).replaceAll("\\s+","");
                int idx = expr.indexOf('(');
                String method = (idx>=0) ? expr.substring(0, idx) : expr;
                if (method.startsWith("this.")) method = method.substring(5);
                if (!method.isEmpty()) pendingClicks.add(new PendingClick(method, loc));
            }


        }

        // ===== سيمانتيك: standalone + استعمال ngIf/ngFor بدون CommonModule =====
        if (comp.standalone && (comp.usedNgIf || comp.usedNgFor) && !comp.hasCommonModule) {
            symbolTable.addSemanticError(
                    "ngIf/ngFor used but CommonModule not imported in this standalone component",
                    comp.loc,
                    "CommonModule"
            );
        }

        // خلّصنا من هالكومبوننت
        compStack.pop();

        return new ComponentNode(selector, standalone, template);
    }



    @Override
    public ASTNode visitClassDefinition(AntlrProjectParser.ClassDefinitionContext ctx) {
        String className = ctx.ID(0).getText();
        ClassBodyNode bodyNode = visitClassBody(ctx.classBody());
        ClassNode cls = new ClassNode(className, List.of(bodyNode));
        // ربط هرمي
        cls.addChild(bodyNode);
        return cls;
    }

    @Override
    public ClassBodyNode visitClassBody(AntlrProjectParser.ClassBodyContext ctx) {
        ClassBodyNode bodyNode = new ClassBodyNode();

        for (AntlrProjectParser.ClassBodyEntryContext entry : ctx.classBodyEntry()) {
            ASTNode node = visit(entry);

            if (node instanceof PropertyNode) {
                bodyNode.addProperty((PropertyNode) node);
                bodyNode.addChild(node);
            } else if (node instanceof MethodNode) {
                bodyNode.addMethod((MethodNode) node);
                bodyNode.addChild(node);
            } else if (node instanceof PrintNode || node instanceof StatementNode) {
                if (node instanceof StatementNode stmt) {
                    ASTNode inner = stmt.getInnerStatement();
                    if (inner instanceof MethodCallNode callNode) {
                        String methodName = callNode.getMethodName();
                        if (symbolTable.lookup(methodName) == null) {
                            String loc = entry.getStart().getLine() + ":" + entry.getStart().getCharPositionInLine();
                            symbolTable.addSemanticError("Use of undefined method", loc, methodName);
                        }
                    }
                }
                bodyNode.addStatement(node);
                bodyNode.addChild(node);
            }
        }
        return bodyNode;
    }

    @Override
    public ASTNode visitPropertyDeclaration(AntlrProjectParser.PropertyDeclarationContext ctx) {
        String variableName = ctx.ID().getText();

        if (symbolTable.existsInCurrentScope(variableName)) {
            String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Duplicate declaration of variable", loc, variableName);
            return new PropertyNode(variableName, "error", ctx.value().getText());
        }

        Object value = ctx.value() != null ? ctx.value().getText() : null;
        String type = inferType(value);
        SymbolTable.Symbol symbol = new SymbolTable.Symbol(variableName, type, value);
        symbolTable.addSymbol(variableName, symbol);

        return new PropertyNode(variableName, type, (String) value);
    }

    @Override
    public ASTNode visitMethodDeclaration(AntlrProjectParser.MethodDeclarationContext ctx) {
        String methodName = ctx.ID().getText();
        String returnType = ctx.type() != null ? ctx.type().getText() : "undefined";

        if (ctx.type() == null) {
            String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Missing return type in method declaration", loc, methodName);
        }

        if (symbolTable.existsInCurrentScope(methodName)) {
            String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Duplicate method declaration", loc, methodName);
            return new MethodNode(methodName + "_duplicate", new ArrayList<>(), returnType, new ArrayList<>());
        }

        List<String> parameters = new ArrayList<>();
        if (ctx.parameterList() != null) {
            for (AntlrProjectParser.ParameterContext paramCtx : ctx.parameterList().parameter()) {
                parameters.add(paramCtx.getText());
            }
        }

        List<ASTNode> body = new ArrayList<>();
        if (ctx.methodBody() != null) {
            for (AntlrProjectParser.StatementContext stmtCtx : ctx.methodBody().statement()) {
                ASTNode stmt = stmtCtx.accept(this);
                if (stmt != null) body.add(stmt);
                else {
                    String loc = stmtCtx.getStart().getLine() + ":" + stmtCtx.getStart().getCharPositionInLine();
                    symbolTable.addSemanticError("Unrecognized or unsupported statement inside method", loc, methodName);
                }
            }
        }

        symbolTable.addSymbol(methodName, new SymbolTable.Symbol(methodName, "function", null));

        MethodNode m = new MethodNode(methodName, parameters, returnType, body);
        // ربط هرمي
        for (ASTNode stmt : body) m.addChild(stmt);
        return m;
    }

    @Override
    public ASTNode visitParameter(AntlrProjectParser.ParameterContext ctx) {
        return new ParameterNode(ctx.ID().getText(), ctx.type().getText());
    }

    @Override
    public ASTNode visitParameterList(AntlrProjectParser.ParameterListContext ctx) {
        List<ParameterNode> parameters = new ArrayList<>();
        for (AntlrProjectParser.ParameterContext paramCtx : ctx.parameter()) {
            parameters.add((ParameterNode) visit(paramCtx));
        }
        return new ParameterListNode(parameters);
    }

    @Override
    public ASTNode visitMethodBody(AntlrProjectParser.MethodBodyContext ctx) {
        List<ASTNode> statements = new ArrayList<>();
        for (AntlrProjectParser.StatementContext stmtCtx : ctx.statement()) {
            statements.add(visit(stmtCtx));
        }
        MethodBodyNode mb = new MethodBodyNode(statements);
        for (ASTNode s : statements) mb.addChild(s); // ربط هرمي
        return mb;
    }

    @Override
    public ASTNode visitExprAssign(AntlrProjectParser.ExprAssignContext ctx) {
        String varName = ctx.qualifiedName().getText();
        if (symbolTable.lookup(varName) == null) {
            String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Use of undeclared variable", loc, varName);
        }
        return new ExpressionNode(ctx.getText());
    }

    // methodCall: #MethodCallExprArgs | #MethodCallExprEmpty
    @Override
    public ASTNode visitMethodCallExprArgs(AntlrProjectParser.MethodCallExprArgsContext ctx) {
        String methodName = ctx.qualifiedName().getText();
        List<String> args = new ArrayList<>();
        if (ctx.argumentList() != null) {
            for (AntlrProjectParser.ExpressionContext arg : ctx.argumentList().expression()) {
                args.add(arg.getText());
            }
        }
        SymbolTable.Symbol sym = symbolTable.lookup(methodName);
        if (sym == null) {
            String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Use of undefined method", loc, methodName);
            return new MethodCallNode(methodName + "_undefined", args);
        }
        return new MethodCallNode(methodName, args);
    }

    @Override
    public ASTNode visitMethodCallExprEmpty(AntlrProjectParser.MethodCallExprEmptyContext ctx) {
        String methodName = ctx.qualifiedName().getText();
        if (symbolTable.lookup(methodName) == null) {
            String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Use of undefined method", loc, methodName);
        }
        return new MethodCallNode(methodName, new ArrayList<>());
    }

    // قيم وأنواع وطباعة
    @Override public ASTNode visitValue(AntlrProjectParser.ValueContext ctx) { return new ValueNode(ctx.getText()); }
    @Override public ASTNode visitType(AntlrProjectParser.TypeContext ctx) { return new TypeNode(ctx.getText()); }

    @Override
    public ASTNode visitPrintStatment(AntlrProjectParser.PrintStatmentContext ctx) {
        // PRINT LPAREN (STRING | ID | NUMBER) RPAREN SEMICOLON
        return new PrintNode(ctx.getChild(2).getText());
    }

    // ======================================
    // HTML / Angular
    // ======================================
    @Override
    public ASTNode visitPureHtmlDefinition(AntlrProjectParser.PureHtmlDefinitionContext ctx) {
        List<ASTNode> elements = new ArrayList<>();
        if (ctx.children != null) {
            for (ParseTree child : ctx.children) {
                ASTNode node = visit(child);
                if (node != null) elements.add(node);
            }
        }
        PureHtmlNode n = new PureHtmlNode(elements);
        n.addChildren(elements); // ربط هرمي
        return n;
    }

    @Override
    public ASTNode visitClickDefinition(AntlrProjectParser.ClickDefinitionContext ctx) {
        String raw = ctx.STRING().getText().replaceAll("['\"]", ""); // مثلاً: doThing() أو save(1)
        // استخرج اسم الميثود فقط (قبل أول قوس)
        String method = raw.replaceAll("\\s+", "");
        int paren = method.indexOf('(');
        if (paren >= 0) method = method.substring(0, paren);

        // خزّن المرجع المعلّق مع المكان
        String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
        pendingClicks.add(new PendingClick(method, loc));

        // (لو بدك تبقي الـ AST كما هو)
        return new ClickNode(ctx.ID().getText(), raw);
    }


    @Override
    public ASTNode visitHtmlDefinition(AntlrProjectParser.HtmlDefinitionContext ctx) {
        if (ctx.OPEN_INTERPOLATION() != null && ctx.CLOSE_INTERPOLATION() != null) {
            if (ctx.ID() != null && !ctx.ID().isEmpty()) {
                String varName = ctx.ID(0).getText();
                SymbolTable.Symbol sym = symbolTable.lookup(varName);
                if (sym == null) {
                    String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
                    symbolTable.addSemanticError("Use of undeclared variable in interpolation", loc, varName);
                    return new HtmlDefinitionNode("{{" + varName + "}}", "undefined");
                } else {
                    return new HtmlDefinitionNode("{{" + varName + "}}", sym.getType());
                }
            }
        }
        return new HtmlDefinitionNode(ctx.getText(), "undefined");
    }

    @Override
    public ASTNode visitNgIfDefinition(AntlrProjectParser.NgIfDefinitionContext ctx) {
        usedNgIf = true; // تتبع استخدام ngIf

        String expression = ctx.STRING().getText().replaceAll("['\"]", "");
        java.util.List<ASTNode> content = new java.util.ArrayList<>();
        for (var child : ctx.pureHtmlDefinition()) {
            content.add(visit(child));
        }

        NgIfNode n = new NgIfNode(expression, content);
        n.addChildren(content);
        return n;
    }

    @Override
    public ASTNode visitNgForDefinition(AntlrProjectParser.NgForDefinitionContext ctx) {
        usedNgFor = true; // تتبع استخدام ngFor

        String expression = ctx.STRING().getText().replaceAll("['\"]", "");
        java.util.List<ASTNode> content = new java.util.ArrayList<>();
        for (var child : ctx.pureHtmlDefinition()) {
            content.add(visit(child));
        }

        NgForNode n = new NgForNode(expression, content);
        n.addChildren(content);
        return n;
    }


    @Override
    public ASTNode visitStyleDefinition(AntlrProjectParser.StyleDefinitionContext ctx) {
        String property = ctx.ID().getText();
        String value = ctx.STRING().getText().replaceAll("['\"]", "");
        List<ASTNode> content = new ArrayList<>();
        for (var child : ctx.pureHtmlDefinition()) content.add(visit(child));
        StyleNode n = new StyleNode(property, value, content);
        n.addChildren(content); // ربط هرمي
        return n;
    }

    @Override
    public ASTNode visitAngularVariable(AntlrProjectParser.AngularVariableContext ctx) {
        String name = ctx.ID().getText();
        SymbolTable.Symbol symbol = symbolTable.lookup(name);
        if (symbol == null) {
            String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Use of undeclared variable", loc, name);
            return new AngularVariableNode(name, "undefined", null);
        }
        return new AngularVariableNode(name, symbol.getType(), symbol.getValue());
    }

    @Override public ASTNode visitQualifiedName(AntlrProjectParser.QualifiedNameContext ctx) {
        return new QualifiedNameNode(ctx.getText());
    }

    @Override
    public ASTNode visitExprMethodCall(AntlrProjectParser.ExprMethodCallContext ctx) {
        // سيفعّل visitMethodCallExprArgs/Empty بحسب البديل
        return visit(ctx.methodCall());
    }

    @Override
    public ASTNode visitHtmlElement(AntlrProjectParser.HtmlElementContext ctx) {
        return new HtmlElementNode(ctx.getText());
    }

    @Override
    public ASTNode visitEmbeddedHTML(AntlrProjectParser.EmbeddedHTMLContext ctx) {
        return new EmbeddedHTMLNode(ctx.getText());
    }

    @Override
    public ASTNode visitText(AntlrProjectParser.TextContext ctx) {
        return new TextNode(ctx.getText());
    }

    // برنامج كامل: اربط كل الـ entries كأطفال
    @Override
    public ASTNode visitProgram(AntlrProjectParser.ProgramContext ctx) {
        java.util.List<ASTNode> statements = new java.util.ArrayList<>();
        for (AntlrProjectParser.ProgramEntryContext entry : ctx.programEntry()) {
            ASTNode node = visit(entry);
            if (node != null) statements.add(node);
        }

        // ✅ بعد زيارة كل شيء صار عندنا الميثودات في الـ symbol table
        for (PendingClick pc : pendingClicks) {
            // تجاهل أسماء فاضية (لو ما قدرنا نقرأ الاسم)
            if (pc.methodName == null || pc.methodName.isEmpty()) continue;

            // دعم this.method
            String name = pc.methodName.startsWith("this.") ? pc.methodName.substring(5) : pc.methodName;

            if (symbolTable.lookup(name) == null) {
                symbolTable.addSemanticError("Use of undefined method in (click)", pc.loc, name);
            }
        }
        pendingClicks.clear();

        ProgramNode program = new ProgramNode(statements);
        for (ASTNode n : statements) program.addChild(n);

        // ✅ ابقِ تحقق CommonModule كما لديك (أو حسّنه لاحقًا per-component)
        if ((usedNgIf || usedNgFor) && !anyStandaloneWithCommonModule) {
            symbolTable.addSemanticError(
                    "ngIf/ngFor used but CommonModule not imported in any standalone component",
                    "0:0",
                    "CommonModule"
            );
        }
        // ✅ تحقق المتغيرات المستخدمة في {{ ... }} بعد اكتمال بناء الـ symbol table
        // تحقق {{ ... }} بعد اكتمال بناء الـ symbol table
        for (PendingInterp pi : pendingInterps) {
            if (pi.varName == null || pi.varName.isEmpty()) continue;

            String name = pi.varName;
            if (name.startsWith("this.")) name = name.substring(5);
            String root = name.contains(".") ? name.substring(0, name.indexOf('.')) : name;

            if (symbolTable.lookup(root) == null) {
                symbolTable.addSemanticError("Use of undeclared variable in interpolation", pi.loc, pi.varName);
            }
        }
        pendingInterps.clear();



        return program;
    }


}

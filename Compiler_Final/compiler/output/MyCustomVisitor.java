import ast.*;
import gen.AntlrProjectParser;
import gen.AntlrProjectParserBaseVisitor;
import org.antlr.v4.runtime.tree.ParseTree;
import symboltable.SymbolTable;

import java.util.ArrayList;

public class MyCustomVisitor extends AntlrProjectParserBaseVisitor<ASTNode> {

    // ===== Helpers & State =====
    private static class PendingClick {
        final String methodName, loc;
        PendingClick(String m, String l){methodName=m;loc=l;}
    }
    private static class PendingInterp {
        final String varName, loc;
        PendingInterp(String v, String l){varName=v;loc=l;}
    }
    private static class CompState {
        boolean standalone, hasCommonModule, usedNgIf, usedNgFor;
        String selector, loc;
        java.util.Set<String> templateVars = new java.util.HashSet<>();
    }

    private final java.util.Deque<CompState> compStack = new java.util.ArrayDeque<>();
    private final java.util.List<PendingInterp> pendingInterps = new java.util.ArrayList<>();
    private final java.util.List<PendingClick>  pendingClicks  = new java.util.ArrayList<>();
    private final java.util.Set<String> seenSelectors  = new java.util.HashSet<>();
    private final java.util.Set<String> allTemplateVars = new java.util.HashSet<>(); // let vars + #refs

    // لتفادي الـ duplicates لما نعمل pre-scan
    private final java.util.Set<String> preseededProps   = new java.util.HashSet<>();
    private final java.util.Set<String> preseededMethods = new java.util.HashSet<>();

    private boolean usedNgIf = false, usedNgFor = false, anyStandaloneWithCommonModule = false;

    private final SymbolTable symbolTable = new SymbolTable();

    public SymbolTable getSymbolTable(){ return symbolTable; }

    private String inferType(Object value){
        if (value == null) return "undefined";
        String s = value.toString();
        if ("true".equals(s) || "false".equals(s)) return "boolean";
        if (s.matches("\\d+")) return "number";
        if (s.startsWith("\"") && s.endsWith("\"")) return "string";
        return "unknown";
    }

    private boolean isInsideMethodBody(ParseTree node){
        ParseTree p=node;
        while(p!=null){
            if (p instanceof AntlrProjectParser.MethodBodyContext) return true;
            if (p instanceof AntlrProjectParser.ClassBodyContext)  return false;
            p=p.getParent();
        }
        return false;
    }

    // ===== Forwarders =====
    @Override public ASTNode visitImportStmt  (AntlrProjectParser.ImportStmtContext   ctx){ return visitImportStatement(ctx.importStatement()); }
    @Override public ASTNode visitComponentDef(AntlrProjectParser.ComponentDefContext ctx){ return visitComponentDefinition(ctx.componentDefinition()); }
    @Override public ASTNode visitClassDef    (AntlrProjectParser.ClassDefContext     ctx){ return visitClassDefinition(ctx.classDefinition()); }
    @Override public ASTNode visitHtmlPureDef (AntlrProjectParser.HtmlPureDefContext  ctx){ return visitPureHtmlDefinition(ctx.pureHtmlDefinition()); }

    @Override public ASTNode visitHtmlNgIf (AntlrProjectParser.HtmlNgIfContext  ctx){ return visitNgIfDefinition(ctx.ngIfDefinition()); }
    @Override public ASTNode visitHtmlNgFor(AntlrProjectParser.HtmlNgForContext ctx){ return visitNgForDefinition(ctx.ngForDefinition()); }
    @Override public ASTNode visitHtmlStyle(AntlrProjectParser.HtmlStyleContext ctx){ return visitStyleDefinition(ctx.styleDefinition()); }

    @Override public ASTNode visitPropertyDecl(AntlrProjectParser.PropertyDeclContext ctx){ return visitPropertyDeclaration(ctx.propertyDeclaration()); }
    @Override public ASTNode visitMethodDecl  (AntlrProjectParser.MethodDeclContext   ctx){ return visitMethodDeclaration(ctx.methodDeclaration()); }
    @Override public ASTNode visitPrintDecl   (AntlrProjectParser.PrintDeclContext    ctx){ return visitPrintStatment(ctx.printStatment()); }
    @Override public ASTNode visitStmtDecl    (AntlrProjectParser.StmtDeclContext     ctx){
        ASTNode n = visit(ctx.statement());
        if (n==null) return new StatementNode(new ExpressionNode(ctx.getText()));
        return n;
    }

    // ===== Statements =====
    @Override public ASTNode visitMethodCallStmt(AntlrProjectParser.MethodCallStmtContext ctx){
        ASTNode call = visit(ctx.methodCall());
        if (call==null){
            String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Invalid method call", loc, "unknown");
            return new StatementNode(new ExpressionNode("invalid_method_call"));
        }
        if (call instanceof MethodCallNode node){
            String methodName = node.getMethodName();
            if (symbolTable.lookup(methodName)==null){
                String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
                symbolTable.addSemanticError("Use of undefined method '"+methodName+"'", loc, methodName);
            }
            return new StatementNode(node);
        }
        return new StatementNode(call);
    }
    @Override public ASTNode visitExprStmt(AntlrProjectParser.ExprStmtContext ctx){
        ASTNode expr = visit(ctx.expression());
        return new StatementNode(expr);
    }
    @Override public ASTNode visitPrintStmt(AntlrProjectParser.PrintStmtContext ctx){
        ASTNode print = visit(ctx.printStatment());
        return new StatementNode(print);
    }
    @Override public ASTNode visitVarDeclStmt(AntlrProjectParser.VarDeclStmtContext ctx){
        String varName = ctx.variableDeclarationStatement().varName.getText();
        String type = (ctx.variableDeclarationStatement().varType!=null)
                ? ctx.variableDeclarationStatement().varType.getText()
                : inferType(ctx.variableDeclarationStatement().val.getText());
        if (symbolTable.existsInCurrentScope(varName)){
            String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Duplicate declaration of variable", loc, varName);
            return new StatementNode(new ExpressionNode("duplicate_"+varName));
        }
        symbolTable.addSymbol(varName, new SymbolTable.Symbol(varName, type, ctx.variableDeclarationStatement().val.getText()));
        return new StatementNode(new ExpressionNode(varName+" = "+ctx.variableDeclarationStatement().val.getText()));
    }

    // ===== Core rules =====
    @Override
    public ASTNode visitImportStatement(AntlrProjectParser.ImportStatementContext ctx){
        String text = ctx.getText(); // import{X}from'pkg';
        String source = "";
        java.util.regex.Matcher mSrc = java.util.regex.Pattern.compile("from\\s*([\"'])(.*?)\\1").matcher(text);
        if (mSrc.find()) source = mSrc.group(2);

        String imported = "unknown";
        int lb = text.indexOf('{');
        if (lb>=0){
            int rb = text.indexOf('}', lb+1);
            if (rb>lb){
                String inside = text.substring(lb+1, rb);
                String[] parts = inside.split(",");
                if (parts.length>0) imported = parts[0].trim();
            }
        } else {
            java.util.regex.Matcher mOne = java.util.regex.Pattern.compile("import\\s+([A-Za-z_][A-Za-z0-9_]*)").matcher(text);
            if (mOne.find()) imported = mOne.group(1);
        }
        return new ImportNode(imported, source);
    }

    @Override
    public ASTNode visitComponentDefinition(AntlrProjectParser.ComponentDefinitionContext ctx){
        CompState comp = new CompState();
        comp.loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
        compStack.push(comp);

        String selector=null, template=null; boolean standalone=false;
        java.util.List<String> importsIds = new java.util.ArrayList<>();

        if (ctx.componentProp()!=null){
            for (var prop: ctx.componentProp()){
                if (prop.selectorDefinition()!=null){
                    var sdef = prop.selectorDefinition();
                    if (sdef.STRING()!=null) selector = sdef.STRING().getText().replaceAll("['\"]","");
                    else if (sdef.CHAR()!=null) selector = sdef.CHAR().getText().replaceAll("['\"]","");
                } else if (prop.standaloneDefinition()!=null){
                    var st = prop.standaloneDefinition();
                    if (st.BOOLEAN()!=null) standalone = "true".equals(st.BOOLEAN().getText());
                } else if (prop.templateDefinition()!=null){
                    var td = prop.templateDefinition();
                    if (td.TEMPLATE_LITERAL()!=null) template = td.TEMPLATE_LITERAL().getText();
                } else if (prop.importsDefinition()!=null){
                    for (var id: prop.importsDefinition().ID()) importsIds.add(id.getText());
                }
            }
        }
        // 🔁 Fallback: التقط template من النص لو ما قدر الجرامر
        if (template==null){
            String all = ctx.getText();
            java.util.regex.Matcher mTpl = java.util.regex.Pattern
                    .compile("template\\s*:\\s*`([\\s\\S]*?)`").matcher(all);
            if (mTpl.find()){
                template = "`"+mTpl.group(1)+"`";
            }
        }

        if (selector==null){
            symbolTable.addSemanticError("Missing selector string", comp.loc, "selector");
        } else if (!seenSelectors.add(selector)){
            symbolTable.addSemanticError("Duplicate component selector", comp.loc, selector);
        }

        comp.selector=selector; comp.standalone=standalone;
        comp.hasCommonModule = importsIds.stream().anyMatch("CommonModule"::equals);
        if (comp.standalone && comp.hasCommonModule) anyStandaloneWithCommonModule = true;

        if (template!=null){
            String raw=template;
            if (raw.startsWith("`")&&raw.endsWith("`")) raw = raw.substring(1, raw.length()-1);

            if (raw.contains("*ngIf"))  comp.usedNgIf  = true;
            if (raw.contains("*ngFor")) comp.usedNgFor = true;

            // let <x>
            java.util.regex.Matcher mForVar = java.util.regex.Pattern
                    .compile("\\*ngFor[^>]*\\blet\\s+([A-Za-z_][A-Za-z0-9_]*)", java.util.regex.Pattern.DOTALL)
                    .matcher(raw);
            while (mForVar.find()){
                String v=mForVar.group(1);
                comp.templateVars.add(v); allTemplateVars.add(v);
            }
            // #refs
            java.util.regex.Matcher mRef = java.util.regex.Pattern.compile("#([A-Za-z_][A-Za-z0-9_]*)").matcher(raw);
            while (mRef.find()){
                String ref=mRef.group(1);
                comp.templateVars.add(ref); allTemplateVars.add(ref);
            }
            // of <collection>
            java.util.regex.Matcher mOf = java.util.regex.Pattern
                    .compile("\\*ngFor[^>]*\\bof\\s+([A-Za-z_][A-Za-z0-9_]*)", java.util.regex.Pattern.DOTALL)
                    .matcher(raw);
            while (mOf.find()){
                String coll=mOf.group(1);
                if (symbolTable.lookup(coll)==null){
                    symbolTable.addSymbol(coll, new SymbolTable.Symbol(coll,"unknown",null));
                    preseededProps.add(coll);
                }
            }
            // {{ ... }}
            java.util.regex.Matcher mInterp = java.util.regex.Pattern
                    .compile("\\{\\{\\s*([A-Za-z_][\\w\\.]*)\\s*\\}\\}")
                    .matcher(raw);
            String loc = comp.loc;
            while (mInterp.find()) pendingInterps.add(new PendingInterp(mInterp.group(1), loc));

            // (click)="..."
            java.util.regex.Matcher mClick = java.util.regex.Pattern
                    .compile("\\(click\\)\\s*=\\s*([\"'])(.*?)\\1").matcher(raw);
            while (mClick.find()){
                String expr = mClick.group(2).replaceAll("\\s+","");
                int idx = expr.indexOf('(');
                String method = (idx>=0)? expr.substring(0,idx): expr;
                if (method.startsWith("this.")) method = method.substring(5);
                if (!method.isEmpty()) pendingClicks.add(new PendingClick(method, loc));
            }
        }

        if (comp.standalone && (comp.usedNgIf||comp.usedNgFor) && !comp.hasCommonModule){
            symbolTable.addSemanticError(
                    "ngIf/ngFor used but CommonModule not imported in this standalone component",
                    comp.loc,"CommonModule");
        }

        compStack.pop();
        return new ComponentNode(selector, standalone, template);
    }

    // ===== Class: pre-scan + normal visit =====
    @Override
    public ASTNode visitClassDefinition(AntlrProjectParser.ClassDefinitionContext ctx){
        String className = ctx.ID(0).getText();

        // 🔍 Pre-scan النص الخام لالتقاط الميثودات والخواص
        String raw = ctx.getText();

        // methods: name(...){  (مع دعم :returnType اختياري)
        java.util.regex.Matcher mMeth = java.util.regex.Pattern.compile(
                "(?s)\\b(?!if\\b|for\\b|while\\b|switch\\b|catch\\b|try\\b|do\\b|return\\b|else\\b|new\\b|throw\\b|get\\b|set\\b|constructor\\b)"
                        + "([A-Za-z_][A-Za-z0-9_]*)\\([^)]*\\)\\s*(?::[^\\{]+)?\\{"
        ).matcher(raw);
        while (mMeth.find()){
            String name = mMeth.group(1);
            if (!"class".equals(name) && symbolTable.lookup(name)==null){
                symbolTable.addSymbol(name, new SymbolTable.Symbol(name,"function",null));
                preseededMethods.add(name);
            }
        }

        // properties: prop[:type]?=...;
        java.util.regex.Matcher mProp = java.util.regex.Pattern.compile(
                "(?s)\\b([A-Za-z_][A-Za-z0-9_]*)\\s*(?::[^=;]+)?=([^;]+);"
        ).matcher(raw);
        while (mProp.find()){
            String vname = mProp.group(1);
            String rhs   = mProp.group(2);
            if (symbolTable.lookup(vname)==null){
                symbolTable.addSymbol(vname, new SymbolTable.Symbol(vname, inferType(rhs), rhs));
                preseededProps.add(vname);
            }
        }

        // زيارة عادية
        ClassBodyNode bodyNode = visitClassBody(ctx.classBody());
        ClassNode cls = new ClassNode(className, java.util.List.of(bodyNode));
        cls.addChild(bodyNode);
        return cls;
    }

    @Override
    public ClassBodyNode visitClassBody(AntlrProjectParser.ClassBodyContext ctx){
        ClassBodyNode bodyNode = new ClassBodyNode();
        for (AntlrProjectParser.ClassBodyEntryContext entry: ctx.classBodyEntry()){
            ASTNode node = visit(entry);
            if (node instanceof PropertyNode){
                bodyNode.addProperty((PropertyNode) node);
                bodyNode.addChild(node);
            } else if (node instanceof MethodNode){
                bodyNode.addMethod((MethodNode) node);
                bodyNode.addChild(node);
            } else if (node instanceof PrintNode || node instanceof StatementNode){
                if (node instanceof StatementNode stmt){
                    ASTNode inner = stmt.getInnerStatement();
                    if (inner instanceof MethodCallNode callNode){
                        String methodName = callNode.getMethodName();
                        if (symbolTable.lookup(methodName)==null){
                            String loc = entry.getStart().getLine()+":"+entry.getStart().getCharPositionInLine();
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
            if (preseededProps.contains(variableName)) {
                // لا تعدّل sym.value أو sym.type لأنهم private
                String nodeText = ctx.getText();
                java.util.regex.Matcher m =
                        java.util.regex.Pattern.compile("=([^;]+)").matcher(nodeText);
                String rhs = m.find() ? m.group(1) : null;

                SymbolTable.Symbol sym = symbolTable.lookup(variableName);
                return new PropertyNode(
                        variableName,
                        (sym != null ? sym.getType() : "unknown"),  // <-- استخدم getter
                        rhs
                );
            } else {
                String loc = ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
                symbolTable.addSemanticError("Duplicate declaration of variable", loc, variableName);

                String nodeText = ctx.getText();
                java.util.regex.Matcher m =
                        java.util.regex.Pattern.compile("=([^;]+)").matcher(nodeText);
                String rhs = m.find() ? m.group(1) : null;

                return new PropertyNode(variableName, "error", rhs);
            }
        }

        String nodeText = ctx.getText();
        java.util.regex.Matcher m =
                java.util.regex.Pattern.compile("=([^;]+)").matcher(nodeText);
        String rhs = m.find() ? m.group(1) : null;

        String type = inferType(rhs);
        symbolTable.addSymbol(variableName, new SymbolTable.Symbol(variableName, type, rhs));
        return new PropertyNode(variableName, type, rhs);
    }

    @Override
    public ASTNode visitMethodDeclaration(AntlrProjectParser.MethodDeclarationContext ctx){
        String methodName = ctx.ID().getText();
        String returnType = (ctx.type()!=null)? ctx.type().getText(): "undefined";

        if (ctx.type()==null){
            String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Missing return type in method declaration", loc, methodName);
        }

        if (symbolTable.existsInCurrentScope(methodName)){
            if (preseededMethods.contains(methodName)){
                // الميثود كان preseeded — لا ترمي duplicate
            } else {
                String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
                symbolTable.addSemanticError("Duplicate method declaration", loc, methodName);
                return new MethodNode(methodName+"_duplicate", new ArrayList<>(), returnType, new ArrayList<>());
            }
        } else {
            symbolTable.addSymbol(methodName, new SymbolTable.Symbol(methodName,"function",null));
        }

        java.util.List<String> parameters = new java.util.ArrayList<>();
        if (ctx.parameterList()!=null){
            for (AntlrProjectParser.ParameterContext p: ctx.parameterList().parameter()) parameters.add(p.getText());
        }

        java.util.List<ASTNode> body = new java.util.ArrayList<>();
        if (ctx.methodBody()!=null){
            for (AntlrProjectParser.StatementContext s: ctx.methodBody().statement()){
                ASTNode stmt = s.accept(this);
                if (stmt==null) stmt = new StatementNode(new ExpressionNode(s.getText()));
                body.add(stmt);
            }
        }

        MethodNode mNode = new MethodNode(methodName, parameters, returnType, body);
        for (ASTNode s: body) mNode.addChild(s);
        return mNode;
    }

    @Override public ASTNode visitParameter(AntlrProjectParser.ParameterContext ctx){ return new ParameterNode(ctx.ID().getText(), ctx.type().getText()); }
    @Override public ASTNode visitParameterList(AntlrProjectParser.ParameterListContext ctx){
        java.util.List<ParameterNode> parameters = new java.util.ArrayList<>();
        for (AntlrProjectParser.ParameterContext p: ctx.parameter()) parameters.add((ParameterNode) visit(p));
        return new ParameterListNode(parameters);
    }
    @Override public ASTNode visitMethodBody(AntlrProjectParser.MethodBodyContext ctx){
        java.util.List<ASTNode> statements = new java.util.ArrayList<>();
        for (AntlrProjectParser.StatementContext s: ctx.statement()) statements.add(visit(s));
        MethodBodyNode mb = new MethodBodyNode(statements);
        for (ASTNode x: statements) mb.addChild(x);
        return mb;
    }

    @Override
    public ASTNode visitExprAssign(AntlrProjectParser.ExprAssignContext ctx){
        String full = ctx.qualifiedName().getText(); // this.x أو x أو x.y
        String name = full.startsWith("this.")? full.substring(5): full;
        String root = name.contains(".")? name.substring(0, name.indexOf('.')): name;

        if (symbolTable.lookup(root)==null){
            if (!isInsideMethodBody(ctx)){
                String rhs = ctx.expression().getText();
                symbolTable.addSymbol(root, new SymbolTable.Symbol(root,"unknown",rhs));
                preseededProps.add(root);
            } else {
                String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
                symbolTable.addSemanticError("Use of undeclared variable", loc, name);
            }
        }
        return new ExpressionNode(ctx.getText());
    }

    // ===== Calls =====
    @Override
    public ASTNode visitMethodCallExprArgs(AntlrProjectParser.MethodCallExprArgsContext ctx){
        String methodName = ctx.qualifiedName().getText();
        java.util.List<String> args = new java.util.ArrayList<>();
        if (ctx.argumentList()!=null){
            for (AntlrProjectParser.ExpressionContext a: ctx.argumentList().expression()) args.add(a.getText());
        }
        if (symbolTable.lookup(methodName)==null){
            String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Use of undefined method", loc, methodName);
            return new MethodCallNode(methodName+"_undefined", args);
        }
        return new MethodCallNode(methodName, args);
    }
    @Override
    public ASTNode visitMethodCallExprEmpty(AntlrProjectParser.MethodCallExprEmptyContext ctx){
        String methodName = ctx.qualifiedName().getText();
        if (symbolTable.lookup(methodName)==null){
            String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Use of undefined method", loc, methodName);
        }
        return new MethodCallNode(methodName, new java.util.ArrayList<>());
    }

    // ===== Values / Types / Print =====
    @Override public ASTNode visitValue(AntlrProjectParser.ValueContext ctx){ return new ValueNode(ctx.getText()); }
    @Override public ASTNode visitType (AntlrProjectParser.TypeContext  ctx){ return new TypeNode (ctx.getText()); }
    @Override public ASTNode visitPrintStatment(AntlrProjectParser.PrintStatmentContext ctx){ return new PrintNode(ctx.getChild(2).getText()); }

    // ===== HTML / Angular =====
    @Override
    public ASTNode visitPureHtmlDefinition(AntlrProjectParser.PureHtmlDefinitionContext ctx){
        java.util.List<ASTNode> elements = new java.util.ArrayList<>();
        if (ctx.children!=null){
            for (ParseTree child: ctx.children){
                ASTNode node = visit(child);
                if (node!=null) elements.add(node);
            }
        }
        PureHtmlNode n = new PureHtmlNode(elements);
        n.addChildren(elements);
        return n;
    }

    @Override
    public ASTNode visitClickDefinition(AntlrProjectParser.ClickDefinitionContext ctx){
        String txt = ctx.getText();
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("=\\s*([\"'])(.*?)\\1").matcher(txt);
        String raw=""; if (m.find()) raw = m.group(2);

        String method = raw.replaceAll("\\s+","");
        int paren = method.indexOf('(');
        if (paren>=0) method = method.substring(0, paren);
        if (method.startsWith("this.")) method = method.substring(5);

        String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
        if (!method.isEmpty()) pendingClicks.add(new PendingClick(method, loc));

        String attr = (ctx.ID()!=null? ctx.ID().getText(): "click");
        return new ClickNode(attr, raw);
    }

    @Override
    public ASTNode visitHtmlDefinition(AntlrProjectParser.HtmlDefinitionContext ctx){
        if (ctx.OPEN_INTERPOLATION()!=null && ctx.CLOSE_INTERPOLATION()!=null){
            if (ctx.ID()!=null && !ctx.ID().isEmpty()){
                String varName = ctx.ID(0).getText();
                SymbolTable.Symbol sym = symbolTable.lookup(varName);
                if (sym==null){
                    String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
                    symbolTable.addSemanticError("Use of undeclared variable in interpolation", loc, varName);
                    return new HtmlDefinitionNode("{{"+varName+"}}", "undefined");
                } else {
                    return new HtmlDefinitionNode("{{"+varName+"}}", sym.getType());
                }
            }
        }
        return new HtmlDefinitionNode(ctx.getText(), "undefined");
    }

    @Override
    public ASTNode visitNgIfDefinition(AntlrProjectParser.NgIfDefinitionContext ctx){
        usedNgIf = true;
        String txt = ctx.getText();
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("=\\s*([\"'])(.*?)\\1").matcher(txt);
        String expression=""; if (m.find()) expression = m.group(2);
        java.util.List<ASTNode> content = new java.util.ArrayList<>();
        for (var child: ctx.pureHtmlDefinition()) content.add(visit(child));
        NgIfNode n = new NgIfNode(expression, content); n.addChildren(content); return n;
    }

    @Override
    public ASTNode visitNgForDefinition(AntlrProjectParser.NgForDefinitionContext ctx){
        usedNgFor = true;
        String txt = ctx.getText();
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("=\\s*([\"'])(.*?)\\1").matcher(txt);
        String expression=""; if (m.find()) expression = m.group(2);
        java.util.List<ASTNode> content = new java.util.ArrayList<>();
        for (var child: ctx.pureHtmlDefinition()) content.add(visit(child));
        NgForNode n = new NgForNode(expression, content); n.addChildren(content); return n;
    }

    @Override
    public ASTNode visitStyleDefinition(AntlrProjectParser.StyleDefinitionContext ctx){
        String property = ctx.ID().getText();
        String txt = ctx.getText();
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("=\\s*([\"'])(.*?)\\1").matcher(txt);
        String value=""; if (m.find()) value = m.group(2);
        java.util.List<ASTNode> content = new java.util.ArrayList<>();
        for (var child: ctx.pureHtmlDefinition()) content.add(visit(child));
        StyleNode n = new StyleNode(property, value, content); n.addChildren(content); return n;
    }

    @Override public ASTNode visitAngularVariable(AntlrProjectParser.AngularVariableContext ctx){
        String name = ctx.ID().getText();
        SymbolTable.Symbol symbol = symbolTable.lookup(name);
        if (symbol==null){
            String loc = ctx.getStart().getLine()+":"+ctx.getStart().getCharPositionInLine();
            symbolTable.addSemanticError("Use of undeclared variable", loc, name);
            return new AngularVariableNode(name, "undefined", null);
        }
        return new AngularVariableNode(name, symbol.getType(), symbol.getValue());
    }

    @Override public ASTNode visitQualifiedName(AntlrProjectParser.QualifiedNameContext ctx){ return new QualifiedNameNode(ctx.getText()); }
    @Override public ASTNode visitExprMethodCall(AntlrProjectParser.ExprMethodCallContext ctx){ return visit(ctx.methodCall()); }
    @Override public ASTNode visitHtmlElement   (AntlrProjectParser.HtmlElementContext    ctx){ return new HtmlElementNode(ctx.getText()); }
    @Override public ASTNode visitEmbeddedHTML  (AntlrProjectParser.EmbeddedHTMLContext   ctx){ return new EmbeddedHTMLNode(ctx.getText()); }
    @Override public ASTNode visitText          (AntlrProjectParser.TextContext           ctx){ return new TextNode(ctx.getText()); }

    // ===== Program =====
    @Override
    public ASTNode visitProgram(AntlrProjectParser.ProgramContext ctx){
        java.util.List<ASTNode> statements = new java.util.ArrayList<>();
        for (AntlrProjectParser.ProgramEntryContext entry: ctx.programEntry()){
            ASTNode node = visit(entry);
            if (node != null) statements.add(node);
        }

        // ===== resolve pending (click) — لا تعمل auto-seed؛ ارمِ خطأ لو الميثود مش معرّف
        for (PendingClick pc : pendingClicks){
            if (pc.methodName == null || pc.methodName.isEmpty()) continue;

            String name = pc.methodName.startsWith("this.") ? pc.methodName.substring(5) : pc.methodName;
            String root = name.contains(".") ? name.substring(0, name.indexOf('.')) : name;

            // إذا كان ref من التمبليت (#fileInput.click) تجاهل
            if (allTemplateVars.contains(root)) continue;

            // الميثود غير معرّف → Semantic error
            if (symbolTable.lookup(name) == null) {
                symbolTable.addSemanticError("Use of undefined method", pc.loc, name);
            }
        }
        pendingClicks.clear();

        ProgramNode program = new ProgramNode(statements);
        for (ASTNode n : statements) program.addChild(n);

        // تحقّق CommonModule مع ngIf/ngFor (على مستوى البرنامج)
        if ((usedNgIf || usedNgFor) && !anyStandaloneWithCommonModule){
            symbolTable.addSemanticError(
                    "ngIf/ngFor used but CommonModule not imported in any standalone component",
                    "0:0", "CommonModule");
        }

        // ===== resolve pending interpolations — لا تعمل auto-seed؛ ارمِ خطأ لو المتغيّر مش معرّف
        for (PendingInterp pi : pendingInterps){
            if (pi.varName == null || pi.varName.isEmpty()) continue;

            String name = pi.varName.startsWith("this.") ? pi.varName.substring(5) : pi.varName;
            String root = name.contains(".") ? name.substring(0, name.indexOf('.')) : name;

            // أسماء محلية (let …) أو #refs ضمن التمبليت مسموحة
            if (allTemplateVars.contains(root)) continue;

            // المتغيّر غير معرّف → Semantic error
            if (symbolTable.lookup(root) == null) {
                symbolTable.addSemanticError("Use of undeclared variable in interpolation", pi.loc, root);
            }
        }
        pendingInterps.clear();

        return program;
    }

}

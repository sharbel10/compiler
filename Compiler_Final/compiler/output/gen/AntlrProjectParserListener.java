package gen;// Generated from C:/Users/Sharbel/Desktop/comp/Compiler_Final/compiler/src/AntlrProjectParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link AntlrProjectParser}.
 */
public interface AntlrProjectParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(AntlrProjectParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(AntlrProjectParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportStmt}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 */
	void enterImportStmt(AntlrProjectParser.ImportStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportStmt}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 */
	void exitImportStmt(AntlrProjectParser.ImportStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ComponentDef}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 */
	void enterComponentDef(AntlrProjectParser.ComponentDefContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ComponentDef}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 */
	void exitComponentDef(AntlrProjectParser.ComponentDefContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassDef}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 */
	void enterClassDef(AntlrProjectParser.ClassDefContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassDef}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 */
	void exitClassDef(AntlrProjectParser.ClassDefContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlPureDef}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 */
	void enterHtmlPureDef(AntlrProjectParser.HtmlPureDefContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlPureDef}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 */
	void exitHtmlPureDef(AntlrProjectParser.HtmlPureDefContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportStatement(AntlrProjectParser.ImportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportStatement(AntlrProjectParser.ImportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#componentDefinition}.
	 * @param ctx the parse tree
	 */
	void enterComponentDefinition(AntlrProjectParser.ComponentDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#componentDefinition}.
	 * @param ctx the parse tree
	 */
	void exitComponentDefinition(AntlrProjectParser.ComponentDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#componentProp}.
	 * @param ctx the parse tree
	 */
	void enterComponentProp(AntlrProjectParser.ComponentPropContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#componentProp}.
	 * @param ctx the parse tree
	 */
	void exitComponentProp(AntlrProjectParser.ComponentPropContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#selectorDefinition}.
	 * @param ctx the parse tree
	 */
	void enterSelectorDefinition(AntlrProjectParser.SelectorDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#selectorDefinition}.
	 * @param ctx the parse tree
	 */
	void exitSelectorDefinition(AntlrProjectParser.SelectorDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#standaloneDefinition}.
	 * @param ctx the parse tree
	 */
	void enterStandaloneDefinition(AntlrProjectParser.StandaloneDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#standaloneDefinition}.
	 * @param ctx the parse tree
	 */
	void exitStandaloneDefinition(AntlrProjectParser.StandaloneDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#templateDefinition}.
	 * @param ctx the parse tree
	 */
	void enterTemplateDefinition(AntlrProjectParser.TemplateDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#templateDefinition}.
	 * @param ctx the parse tree
	 */
	void exitTemplateDefinition(AntlrProjectParser.TemplateDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#importsDefinition}.
	 * @param ctx the parse tree
	 */
	void enterImportsDefinition(AntlrProjectParser.ImportsDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#importsDefinition}.
	 * @param ctx the parse tree
	 */
	void exitImportsDefinition(AntlrProjectParser.ImportsDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#pureHtmlDefinition}.
	 * @param ctx the parse tree
	 */
	void enterPureHtmlDefinition(AntlrProjectParser.PureHtmlDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#pureHtmlDefinition}.
	 * @param ctx the parse tree
	 */
	void exitPureHtmlDefinition(AntlrProjectParser.PureHtmlDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#clickDefinition}.
	 * @param ctx the parse tree
	 */
	void enterClickDefinition(AntlrProjectParser.ClickDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#clickDefinition}.
	 * @param ctx the parse tree
	 */
	void exitClickDefinition(AntlrProjectParser.ClickDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#imgDefinition}.
	 * @param ctx the parse tree
	 */
	void enterImgDefinition(AntlrProjectParser.ImgDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#imgDefinition}.
	 * @param ctx the parse tree
	 */
	void exitImgDefinition(AntlrProjectParser.ImgDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#altImgDefinition}.
	 * @param ctx the parse tree
	 */
	void enterAltImgDefinition(AntlrProjectParser.AltImgDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#altImgDefinition}.
	 * @param ctx the parse tree
	 */
	void exitAltImgDefinition(AntlrProjectParser.AltImgDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#htmlDefinition}.
	 * @param ctx the parse tree
	 */
	void enterHtmlDefinition(AntlrProjectParser.HtmlDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#htmlDefinition}.
	 * @param ctx the parse tree
	 */
	void exitHtmlDefinition(AntlrProjectParser.HtmlDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlNgIf}
	 * labeled alternative in {@link AntlrProjectParser#htmlAndAngularDefinition}.
	 * @param ctx the parse tree
	 */
	void enterHtmlNgIf(AntlrProjectParser.HtmlNgIfContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlNgIf}
	 * labeled alternative in {@link AntlrProjectParser#htmlAndAngularDefinition}.
	 * @param ctx the parse tree
	 */
	void exitHtmlNgIf(AntlrProjectParser.HtmlNgIfContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlNgFor}
	 * labeled alternative in {@link AntlrProjectParser#htmlAndAngularDefinition}.
	 * @param ctx the parse tree
	 */
	void enterHtmlNgFor(AntlrProjectParser.HtmlNgForContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlNgFor}
	 * labeled alternative in {@link AntlrProjectParser#htmlAndAngularDefinition}.
	 * @param ctx the parse tree
	 */
	void exitHtmlNgFor(AntlrProjectParser.HtmlNgForContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlStyle}
	 * labeled alternative in {@link AntlrProjectParser#htmlAndAngularDefinition}.
	 * @param ctx the parse tree
	 */
	void enterHtmlStyle(AntlrProjectParser.HtmlStyleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlStyle}
	 * labeled alternative in {@link AntlrProjectParser#htmlAndAngularDefinition}.
	 * @param ctx the parse tree
	 */
	void exitHtmlStyle(AntlrProjectParser.HtmlStyleContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#ngIfDefinition}.
	 * @param ctx the parse tree
	 */
	void enterNgIfDefinition(AntlrProjectParser.NgIfDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#ngIfDefinition}.
	 * @param ctx the parse tree
	 */
	void exitNgIfDefinition(AntlrProjectParser.NgIfDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#ngForDefinition}.
	 * @param ctx the parse tree
	 */
	void enterNgForDefinition(AntlrProjectParser.NgForDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#ngForDefinition}.
	 * @param ctx the parse tree
	 */
	void exitNgForDefinition(AntlrProjectParser.NgForDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#styleDefinition}.
	 * @param ctx the parse tree
	 */
	void enterStyleDefinition(AntlrProjectParser.StyleDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#styleDefinition}.
	 * @param ctx the parse tree
	 */
	void exitStyleDefinition(AntlrProjectParser.StyleDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#importList}.
	 * @param ctx the parse tree
	 */
	void enterImportList(AntlrProjectParser.ImportListContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#importList}.
	 * @param ctx the parse tree
	 */
	void exitImportList(AntlrProjectParser.ImportListContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#classDefinition}.
	 * @param ctx the parse tree
	 */
	void enterClassDefinition(AntlrProjectParser.ClassDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#classDefinition}.
	 * @param ctx the parse tree
	 */
	void exitClassDefinition(AntlrProjectParser.ClassDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(AntlrProjectParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(AntlrProjectParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropertyDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 */
	void enterPropertyDecl(AntlrProjectParser.PropertyDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropertyDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 */
	void exitPropertyDecl(AntlrProjectParser.PropertyDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MethodDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 */
	void enterMethodDecl(AntlrProjectParser.MethodDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MethodDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 */
	void exitMethodDecl(AntlrProjectParser.MethodDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrintDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 */
	void enterPrintDecl(AntlrProjectParser.PrintDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrintDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 */
	void exitPrintDecl(AntlrProjectParser.PrintDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StmtDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 */
	void enterStmtDecl(AntlrProjectParser.StmtDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StmtDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 */
	void exitStmtDecl(AntlrProjectParser.StmtDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#printStatment}.
	 * @param ctx the parse tree
	 */
	void enterPrintStatment(AntlrProjectParser.PrintStatmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#printStatment}.
	 * @param ctx the parse tree
	 */
	void exitPrintStatment(AntlrProjectParser.PrintStatmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPropertyDeclaration(AntlrProjectParser.PropertyDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPropertyDeclaration(AntlrProjectParser.PropertyDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMethodDeclaration(AntlrProjectParser.MethodDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMethodDeclaration(AntlrProjectParser.MethodDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#visibilityModifier}.
	 * @param ctx the parse tree
	 */
	void enterVisibilityModifier(AntlrProjectParser.VisibilityModifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#visibilityModifier}.
	 * @param ctx the parse tree
	 */
	void exitVisibilityModifier(AntlrProjectParser.VisibilityModifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(AntlrProjectParser.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(AntlrProjectParser.ParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(AntlrProjectParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(AntlrProjectParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(AntlrProjectParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(AntlrProjectParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#complexType}.
	 * @param ctx the parse tree
	 */
	void enterComplexType(AntlrProjectParser.ComplexTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#complexType}.
	 * @param ctx the parse tree
	 */
	void exitComplexType(AntlrProjectParser.ComplexTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#propertyType}.
	 * @param ctx the parse tree
	 */
	void enterPropertyType(AntlrProjectParser.PropertyTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#propertyType}.
	 * @param ctx the parse tree
	 */
	void exitPropertyType(AntlrProjectParser.PropertyTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(AntlrProjectParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(AntlrProjectParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#arrayValue}.
	 * @param ctx the parse tree
	 */
	void enterArrayValue(AntlrProjectParser.ArrayValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#arrayValue}.
	 * @param ctx the parse tree
	 */
	void exitArrayValue(AntlrProjectParser.ArrayValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#keyValuePair}.
	 * @param ctx the parse tree
	 */
	void enterKeyValuePair(AntlrProjectParser.KeyValuePairContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#keyValuePair}.
	 * @param ctx the parse tree
	 */
	void exitKeyValuePair(AntlrProjectParser.KeyValuePairContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#objectValue}.
	 * @param ctx the parse tree
	 */
	void enterObjectValue(AntlrProjectParser.ObjectValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#objectValue}.
	 * @param ctx the parse tree
	 */
	void exitObjectValue(AntlrProjectParser.ObjectValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#methodBody}.
	 * @param ctx the parse tree
	 */
	void enterMethodBody(AntlrProjectParser.MethodBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#methodBody}.
	 * @param ctx the parse tree
	 */
	void exitMethodBody(AntlrProjectParser.MethodBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(AntlrProjectParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(AntlrProjectParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#variableDeclarationStatement}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclarationStatement(AntlrProjectParser.VariableDeclarationStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#variableDeclarationStatement}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclarationStatement(AntlrProjectParser.VariableDeclarationStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MethodCallStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterMethodCallStmt(AntlrProjectParser.MethodCallStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MethodCallStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitMethodCallStmt(AntlrProjectParser.MethodCallStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterExprStmt(AntlrProjectParser.ExprStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitExprStmt(AntlrProjectParser.ExprStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrintStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterPrintStmt(AntlrProjectParser.PrintStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrintStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitPrintStmt(AntlrProjectParser.PrintStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarDeclStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterVarDeclStmt(AntlrProjectParser.VarDeclStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarDeclStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitVarDeclStmt(AntlrProjectParser.VarDeclStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprMethodCall}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprMethodCall(AntlrProjectParser.ExprMethodCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprMethodCall}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprMethodCall(AntlrProjectParser.ExprMethodCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprPrint}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprPrint(AntlrProjectParser.ExprPrintContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPrint}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprPrint(AntlrProjectParser.ExprPrintContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprValue}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprValue(AntlrProjectParser.ExprValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprValue}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprValue(AntlrProjectParser.ExprValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprSub}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprSub(AntlrProjectParser.ExprSubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprSub}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprSub(AntlrProjectParser.ExprSubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprAssign}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprAssign(AntlrProjectParser.ExprAssignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprAssign}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprAssign(AntlrProjectParser.ExprAssignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprAdd}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExprAdd(AntlrProjectParser.ExprAddContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprAdd}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExprAdd(AntlrProjectParser.ExprAddContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MethodCallExprArgs}
	 * labeled alternative in {@link AntlrProjectParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void enterMethodCallExprArgs(AntlrProjectParser.MethodCallExprArgsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MethodCallExprArgs}
	 * labeled alternative in {@link AntlrProjectParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void exitMethodCallExprArgs(AntlrProjectParser.MethodCallExprArgsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MethodCallExprEmpty}
	 * labeled alternative in {@link AntlrProjectParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void enterMethodCallExprEmpty(AntlrProjectParser.MethodCallExprEmptyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MethodCallExprEmpty}
	 * labeled alternative in {@link AntlrProjectParser#methodCall}.
	 * @param ctx the parse tree
	 */
	void exitMethodCallExprEmpty(AntlrProjectParser.MethodCallExprEmptyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void enterArgumentList(AntlrProjectParser.ArgumentListContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void exitArgumentList(AntlrProjectParser.ArgumentListContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(AntlrProjectParser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(AntlrProjectParser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#angularVariable}.
	 * @param ctx the parse tree
	 */
	void enterAngularVariable(AntlrProjectParser.AngularVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#angularVariable}.
	 * @param ctx the parse tree
	 */
	void exitAngularVariable(AntlrProjectParser.AngularVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#angularExpression}.
	 * @param ctx the parse tree
	 */
	void enterAngularExpression(AntlrProjectParser.AngularExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#angularExpression}.
	 * @param ctx the parse tree
	 */
	void exitAngularExpression(AntlrProjectParser.AngularExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#embeddedHTML}.
	 * @param ctx the parse tree
	 */
	void enterEmbeddedHTML(AntlrProjectParser.EmbeddedHTMLContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#embeddedHTML}.
	 * @param ctx the parse tree
	 */
	void exitEmbeddedHTML(AntlrProjectParser.EmbeddedHTMLContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElement(AntlrProjectParser.HtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElement(AntlrProjectParser.HtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#text}.
	 * @param ctx the parse tree
	 */
	void enterText(AntlrProjectParser.TextContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#text}.
	 * @param ctx the parse tree
	 */
	void exitText(AntlrProjectParser.TextContext ctx);
	/**
	 * Enter a parse tree produced by {@link AntlrProjectParser#qualifiedName}.
	 * @param ctx the parse tree
	 */
	void enterQualifiedName(AntlrProjectParser.QualifiedNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link AntlrProjectParser#qualifiedName}.
	 * @param ctx the parse tree
	 */
	void exitQualifiedName(AntlrProjectParser.QualifiedNameContext ctx);
}
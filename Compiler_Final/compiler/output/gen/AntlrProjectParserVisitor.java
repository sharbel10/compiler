package gen;// Generated from C:/Users/Sharbel/Desktop/comp/Compiler_Final/compiler/src/AntlrProjectParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link AntlrProjectParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AntlrProjectParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(AntlrProjectParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportStmt}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStmt(AntlrProjectParser.ImportStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComponentDef}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentDef(AntlrProjectParser.ComponentDefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassDef}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDef(AntlrProjectParser.ClassDefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlPureDef}
	 * labeled alternative in {@link AntlrProjectParser#programEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlPureDef(AntlrProjectParser.HtmlPureDefContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStatement(AntlrProjectParser.ImportStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#componentDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentDefinition(AntlrProjectParser.ComponentDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#componentProp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentProp(AntlrProjectParser.ComponentPropContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#selectorDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorDefinition(AntlrProjectParser.SelectorDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#standaloneDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStandaloneDefinition(AntlrProjectParser.StandaloneDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#templateDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateDefinition(AntlrProjectParser.TemplateDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#importsDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportsDefinition(AntlrProjectParser.ImportsDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#pureHtmlDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPureHtmlDefinition(AntlrProjectParser.PureHtmlDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#clickDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClickDefinition(AntlrProjectParser.ClickDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#imgDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImgDefinition(AntlrProjectParser.ImgDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#altImgDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAltImgDefinition(AntlrProjectParser.AltImgDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#htmlDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlDefinition(AntlrProjectParser.HtmlDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlNgIf}
	 * labeled alternative in {@link AntlrProjectParser#htmlAndAngularDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlNgIf(AntlrProjectParser.HtmlNgIfContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlNgFor}
	 * labeled alternative in {@link AntlrProjectParser#htmlAndAngularDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlNgFor(AntlrProjectParser.HtmlNgForContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlStyle}
	 * labeled alternative in {@link AntlrProjectParser#htmlAndAngularDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlStyle(AntlrProjectParser.HtmlStyleContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#ngIfDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgIfDefinition(AntlrProjectParser.NgIfDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#ngForDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgForDefinition(AntlrProjectParser.NgForDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#styleDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyleDefinition(AntlrProjectParser.StyleDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#importList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportList(AntlrProjectParser.ImportListContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#classDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDefinition(AntlrProjectParser.ClassDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBody(AntlrProjectParser.ClassBodyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyDecl(AntlrProjectParser.PropertyDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDecl(AntlrProjectParser.MethodDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrintDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintDecl(AntlrProjectParser.PrintDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StmtDecl}
	 * labeled alternative in {@link AntlrProjectParser#classBodyEntry}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmtDecl(AntlrProjectParser.StmtDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#printStatment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStatment(AntlrProjectParser.PrintStatmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#propertyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyDeclaration(AntlrProjectParser.PropertyDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDeclaration(AntlrProjectParser.MethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#visibilityModifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVisibilityModifier(AntlrProjectParser.VisibilityModifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(AntlrProjectParser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(AntlrProjectParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(AntlrProjectParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#complexType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComplexType(AntlrProjectParser.ComplexTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#propertyType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyType(AntlrProjectParser.PropertyTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(AntlrProjectParser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#arrayValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayValue(AntlrProjectParser.ArrayValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#keyValuePair}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyValuePair(AntlrProjectParser.KeyValuePairContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#objectValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectValue(AntlrProjectParser.ObjectValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#methodBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodBody(AntlrProjectParser.MethodBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(AntlrProjectParser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#variableDeclarationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarationStatement(AntlrProjectParser.VariableDeclarationStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodCallStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCallStmt(AntlrProjectParser.MethodCallStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStmt(AntlrProjectParser.ExprStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrintStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStmt(AntlrProjectParser.PrintStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarDeclStmt}
	 * labeled alternative in {@link AntlrProjectParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDeclStmt(AntlrProjectParser.VarDeclStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprMethodCall}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprMethodCall(AntlrProjectParser.ExprMethodCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprPrint}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprPrint(AntlrProjectParser.ExprPrintContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprValue}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprValue(AntlrProjectParser.ExprValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprSub}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprSub(AntlrProjectParser.ExprSubContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAssign}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAssign(AntlrProjectParser.ExprAssignContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAdd}
	 * labeled alternative in {@link AntlrProjectParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAdd(AntlrProjectParser.ExprAddContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodCallExprArgs}
	 * labeled alternative in {@link AntlrProjectParser#methodCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCallExprArgs(AntlrProjectParser.MethodCallExprArgsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodCallExprEmpty}
	 * labeled alternative in {@link AntlrProjectParser#methodCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCallExprEmpty(AntlrProjectParser.MethodCallExprEmptyContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#argumentList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgumentList(AntlrProjectParser.ArgumentListContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(AntlrProjectParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#angularVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAngularVariable(AntlrProjectParser.AngularVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#angularExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAngularExpression(AntlrProjectParser.AngularExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#embeddedHTML}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmbeddedHTML(AntlrProjectParser.EmbeddedHTMLContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElement(AntlrProjectParser.HtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#text}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitText(AntlrProjectParser.TextContext ctx);
	/**
	 * Visit a parse tree produced by {@link AntlrProjectParser#qualifiedName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQualifiedName(AntlrProjectParser.QualifiedNameContext ctx);
}
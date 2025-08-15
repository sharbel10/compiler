package ast;

public interface ASTVisitor {
    void visit(ProgramNode node);
    void visit(ClassNode node);
    void visit(MethodNode node);
    void visit(PropertyNode node);
    void visit(ImportNode node);
    void visit(PrintNode node);
    void visit(ClickNode node);
    void visit(NgIfNode node);
    void visit(NgForNode node);
    void visit(StyleNode node);
    void visit(ImgNode node);
    void visit(AltImgNode node);
    void visit(HtmlDefinitionNode node);
    void visit(HtmlElementNode node);
    void visit(HtmlAndAngularNode node);
    void visit(ParameterNode node);
    void visit(ParameterListNode node);
    void visit(MethodCallNode node);
    void visit(MethodBodyNode node);
    void visit(ValueNode node);
    void visit(TypeNode node);
    void visit(StatementNode node);
    void visit(ExpressionNode node);
    void visit(AngularVariableNode node);
    void visit(AngularExpressionNode node);
    void visit(FunctionCallNode node);
    void visit(TextNode node);
    void visit(ComplexTypeNode node);
    void visit(ImportListNode node);
    void visit(ImportsNode node);
    void visit(ObjectValueNode node);
    void visit(KeyValueNode node);
    void visit(QualifiedNameNode node);
    void visit(EmbeddedHTMLNode node);
    void visit(ArgumentListNode node);
    void visit(ArrayValueNode node);
    void visit(ClassBodyNode node);
    void visit(ComponentNode node);
    void visit(SelectorNode node);
    void visit(StandaloneNode node);
    void visit(TemplateNode node);
    void visit(PureHtmlNode node);
    void visit(PropertyTypeNode node);
    void visit(VisibilityModifierNode node);
    void visit(VariableNode node);  // إذا كانت فعلاً عقدة معرفة
}

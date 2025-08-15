package ast;

public class HtmlDefinitionNode extends ASTNode {
    private String expression;

    public HtmlDefinitionNode(String expression, String undefined) {
        this.expression = expression;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "HtmlDefinitionNode { expression: " + expression + " }";
    }
}
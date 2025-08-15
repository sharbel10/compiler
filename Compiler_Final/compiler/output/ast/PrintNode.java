package ast;

public class PrintNode extends ASTNode {
    private String expression;

    public PrintNode(String expression) {
        this.expression = expression;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "PrintNode { expression: " + expression + " }";
    }
}
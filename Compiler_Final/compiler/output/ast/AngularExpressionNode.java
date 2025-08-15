package ast;

public class AngularExpressionNode extends ASTNode {
    private final String expression;  // Holds the angular expression
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    public AngularExpressionNode(String expression) {
        this.expression = expression;
    }

    public String getExpression() {
        return expression;
    }

    @Override
    public String toString() {
        return "AngularExpression: " + expression;
    }
}

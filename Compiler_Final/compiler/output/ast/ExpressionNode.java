
package ast;

public class ExpressionNode extends ASTNode {
    private String expression;  // Holds expression text

    public ExpressionNode(String expression) {
        this.expression = expression;
    }

    public String getExpression() {
        return expression;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "Expression: " + expression;
    }
}

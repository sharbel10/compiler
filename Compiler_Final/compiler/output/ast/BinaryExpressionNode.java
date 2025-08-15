package ast;

public class BinaryExpressionNode extends ASTNode {
    private final String operator;
    private final ASTNode left;
    private final ASTNode right;

    public BinaryExpressionNode(String operator, ASTNode left, ASTNode right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    @Override
    public void accept(ASTVisitor visitor) {

    }

    @Override
    public String toString() {
        return "(" + left + " " + operator + " " + right + ")";
    }
}

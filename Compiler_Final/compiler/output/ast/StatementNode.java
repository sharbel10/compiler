package ast;

public class StatementNode extends ASTNode {
    private ASTNode innerStatement;  // Holds any inner statement like PrintNode or ExpressionNode

    public StatementNode(ASTNode innerStatement) {
        this.innerStatement = innerStatement;
    }

    public ASTNode getInnerStatement() {
        return innerStatement;
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "StatementNode{" + innerStatement + "}";
    }
}

package ast;

import java.util.List;

public class MethodBodyNode extends ASTNode {
    private List<ASTNode> statements;  // Holds method body statements

    public MethodBodyNode(List<ASTNode> statements) {
        this.statements = statements;
    }

    public List<ASTNode> getStatements() {
        return statements;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("MethodBody {\n");
        for (ASTNode stmt : statements) {
            builder.append("  ").append(stmt.toString()).append("\n");
        }
        builder.append("}");
        return builder.toString();
    }
}

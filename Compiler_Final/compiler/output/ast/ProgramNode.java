package ast;

import java.util.List;

public class ProgramNode extends ASTNode {
    private List<ASTNode> statements;  // Holds all nodes (components, imports, classes, etc.)

    public ProgramNode(List<ASTNode> statements) {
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
        StringBuilder builder = new StringBuilder("Program { \n");
        for (ASTNode node : statements) {
            builder.append("  ").append(node.toString()).append("\n");
        }
        builder.append("}");
        return builder.toString();
    }
}


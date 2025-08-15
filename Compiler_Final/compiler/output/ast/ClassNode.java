package ast;

import java.util.List;

public class ClassNode extends ASTNode {
    private String className;
    private List<ASTNode> body; // Body may contain properties, methods, etc.

    public ClassNode(String className, List<ASTNode> body) {
        this.className = className;
        this.body = body;
    }

    public String getClassName() {
        return className;
    }

    public List<ASTNode> getBody() {
        return body;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("Class { name: " + className + ", body: [\n");
        for (ASTNode node : body) {
            builder.append("  ").append(node.toString()).append("\n");
        }
        builder.append("]}");
        return builder.toString();
    }
}

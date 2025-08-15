package ast;

public class TypeNode extends ASTNode {
    private String type;  // Holds type information

    public TypeNode(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "Type: " + type;
    }
}

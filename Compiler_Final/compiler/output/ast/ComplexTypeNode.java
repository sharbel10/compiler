package ast;

public class ComplexTypeNode extends ASTNode {
    private String typeName;  // Holds the complex type name

    public ComplexTypeNode(String typeName) {
        this.typeName = typeName;
    }

    public String getTypeName() {
        return typeName;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "ComplexType: " + typeName;
    }
}

package ast;

public class PropertyTypeNode extends ASTNode {
    private String propertyType;  // Holds the property type

    public PropertyTypeNode(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getPropertyType() {
        return propertyType;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "PropertyType: " + propertyType;
    }
}

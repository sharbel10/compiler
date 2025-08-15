package ast;

public class PropertyNode extends ASTNode {
    private String propertyName;
    private String propertyType;
    private String value;
    public PropertyNode(String propertyName, String propertyType, String value) {
        this.propertyName = propertyName;
        this.propertyType = propertyType;
        this.value= value;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public String getPropertyType() {
        return propertyType;
    }
    public String getPropertyValue() {
        return value;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "PropertyNode{keyword=" + propertyName + ", variable=" + propertyType + ", value=" + value + "}";
    }
}

package ast;

public class VariableNode extends ASTNode {
    private String name;  // Variable name
    private String type;  // Variable type (e.g., int, string, boolean)
    private Object value; // Variable value (optional)

    public VariableNode(String name, String type, Object value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "VariableNode{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", value=" + value +
                '}';
    }
}
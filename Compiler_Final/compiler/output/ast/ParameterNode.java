package ast;

public class ParameterNode extends ASTNode {
    private String name;  // Parameter name
    private String type;  // Parameter type

    public ParameterNode(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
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
        return "Parameter: " + name + ": " + type;
    }
}

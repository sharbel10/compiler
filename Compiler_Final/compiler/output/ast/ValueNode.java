package ast;

public class ValueNode extends ASTNode {
    private String value;  // Holds the value information

    public ValueNode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Value: " + value;
    }
}

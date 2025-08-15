package ast;

public class KeyValueNode extends ASTNode {
    private String key;
    private String value;

    public KeyValueNode(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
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
        return "KeyValue { key: " + key + ", value: " + value + " }";
    }
}

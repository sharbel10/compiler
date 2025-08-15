package ast;

import java.util.List;

public class ObjectValueNode extends ASTNode {
    private List<KeyValueNode> keyValuePairs;

    public ObjectValueNode(List<KeyValueNode> keyValuePairs) {
        this.keyValuePairs = keyValuePairs;
    }

    public List<KeyValueNode> getKeyValuePairs() {
        return keyValuePairs;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "ObjectValue { keyValuePairs: " + keyValuePairs + " }";
    }
}
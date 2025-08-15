package ast;

import java.util.List;

public class ArrayValueNode extends ASTNode {
    private List<String> values;

    public ArrayValueNode(List<String> values) {
        this.values = values;
    }

    public List<String> getValues() {
        return values;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "ArrayValue { values: " + values + " }";
    }
}
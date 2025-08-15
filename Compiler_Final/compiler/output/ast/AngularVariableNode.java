package ast;

public class AngularVariableNode extends ASTNode {
    private String variableName;

    public AngularVariableNode(String name, String variableName, Object value) {
        this.variableName = variableName;
    }

    public String getVariableName() {
        return variableName;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "AngularVariable { name: " + variableName + " }";
    }
}
package ast;

import java.util.List;

public class ParameterListNode extends ASTNode {
    private List<ParameterNode> parameters;  // Holds list of parameters

    public ParameterListNode(List<ParameterNode> parameters) {
        this.parameters = parameters;
    }

    public List<ParameterNode> getParameters() {
        return parameters;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("ParameterList {\n");
        for (ParameterNode param : parameters) {
            builder.append("  ").append(param.toString()).append("\n");
        }
        builder.append("}");
        return builder.toString();
    }
}

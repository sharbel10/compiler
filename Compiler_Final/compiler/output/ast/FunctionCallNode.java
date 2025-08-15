package ast;

import java.util.List;

public class FunctionCallNode extends ASTNode {
    private String functionName;
    private List<String> arguments;

    public FunctionCallNode(String functionName, List<String> arguments) {
        this.functionName = functionName;
        this.arguments = arguments;
    }

    public String getFunctionName() {
        return functionName;
    }

    public List<String> getArguments() {
        return arguments;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "FunctionCall { name: " + functionName + ", arguments: " + arguments + " }";
    }
}
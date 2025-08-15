package ast;

import java.util.List;

public class MethodCallNode extends ASTNode {
    private String methodName;  // Holds method name
    private List<String> arguments;  // Holds arguments passed to the method

    public MethodCallNode(String methodName, List<String> arguments) {
        this.methodName = methodName;
        this.arguments = arguments;
    }

    public String getMethodName() {
        return methodName;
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
        return "MethodCall: " + methodName + "(" + String.join(", ", arguments) + ")";
    }
}

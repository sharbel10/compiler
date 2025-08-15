package ast;

import java.util.List;

public class MethodNode extends ASTNode {
    private String methodName;
    private List<String> parameters; // Parameter names
    private String returnType;
    private List<ASTNode> body; // Method body statements

    // Primary constructor
    public MethodNode(String methodName, List<String> parameters, String returnType, List<ASTNode> body) {
        this.methodName = methodName;
        this.parameters = parameters;
        this.returnType = returnType;
        this.body = body;
    }

    // Secondary constructor (if needed)
    public MethodNode(String methodName, List<ASTNode> body) {
        this.methodName = methodName;
        this.parameters = List.of(); // Empty list for parameters
        this.returnType = "void"; // Default return type
        this.body = body;
    }

    public String getMethodName() {
        return methodName;
    }

    public List<String> getParameters() {
        return parameters;
    }

    public String getReturnType() {
        return returnType;
    }

    public List<ASTNode> getBody() {
        return body;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("Method { name: " + methodName + ", parameters: " + parameters + ", returnType: " + returnType + ", body: [\n");
        if (body != null) {
            for (ASTNode node : body) {
                builder.append("  ").append(node.toString()).append("\n");
            }
        } else {
            builder.append("  null\n");
        }
        builder.append("]}");
        return builder.toString();
    }
}
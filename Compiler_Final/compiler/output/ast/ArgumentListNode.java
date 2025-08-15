package ast;

import java.util.List;

public class ArgumentListNode extends ASTNode {
    private final List<String> arguments;  // Holds the argument list

    public ArgumentListNode(List<String> arguments) {
        this.arguments = arguments;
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
        return "Arguments: " + String.join(", ", arguments);
    }
}

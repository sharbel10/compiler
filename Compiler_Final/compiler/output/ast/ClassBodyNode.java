package ast;

import java.util.ArrayList;
import java.util.List;

public class ClassBodyNode extends ASTNode {
    private final List<PropertyNode> properties = new ArrayList<>();
    private final List<MethodNode> methods = new ArrayList<>();
    private final List<ASTNode> statements = new ArrayList<>();  // ✅ مضاف

    public void addProperty(PropertyNode property) {
        properties.add(property);
    }

    public void addMethod(MethodNode method) {
        methods.add(method);
    }

    public void addStatement(ASTNode statement) {  // ✅ مضاف
        statements.add(statement);
    }

    public List<PropertyNode> getProperties() {
        return properties;
    }

    public List<MethodNode> getMethods() {
        return methods;
    }

    public List<ASTNode> getStatements() {  // ✅ مضاف
        return statements;
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "ClassBodyNode{" +
                "properties=" + properties +
                ", methods=" + methods +
                ", statements=" + statements +  // ✅ مضاف
                '}';
    }
}

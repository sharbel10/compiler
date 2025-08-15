package ast;

import java.util.List;

public class ImportsNode extends ASTNode {
    private List<String> imports;  // Holds a list of import statements

    public ImportsNode(List<String> imports) {
        this.imports = imports;
    }

    public List<String> getImports() {
        return imports;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "Imports: " + String.join(", ", imports);
    }
}

package ast;

import java.util.List;

public class ImportListNode extends ASTNode {
    private List<String> imports;  // Holds list of imported items

    public ImportListNode(List<String> imports) {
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
        return "ImportList: " + String.join(", ", imports);
    }
}

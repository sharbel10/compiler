package ast;

public class ImportNode extends ASTNode {
    private String imported;
    private String source;

    public ImportNode(String imported, String source) {
        this.imported = imported;
        this.source = source;
    }

    public String getImported() {
        return imported;
    }

    public String getSource() {
        return source;
    }

    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "ImportStatement { imported: " + imported + ", source: " + source + " }";
    }
}


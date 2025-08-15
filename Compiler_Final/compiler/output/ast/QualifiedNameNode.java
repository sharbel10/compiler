package ast;

public class QualifiedNameNode extends ASTNode {
    private String qualifiedName;  // Holds qualified name

    public QualifiedNameNode(String qualifiedName) {
        this.qualifiedName = qualifiedName;
    }

    public String getQualifiedName() {
        return qualifiedName;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "QualifiedName: " + qualifiedName;
    }
}

package ast;

public class AltImgNode extends ASTNode {
    private String alt;

    public AltImgNode(String alt) {
        this.alt = alt;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "AltImgNode { alt: " + alt + " }";
    }
}
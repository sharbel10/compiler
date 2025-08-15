package ast;

public class ImgNode extends ASTNode {
    private String src;
    private String alt;

    public ImgNode(String src, String alt) {
        this.src = src;
        this.alt = alt;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "ImgNode { src: " + src + ", alt: " + alt + " }";
    }
}
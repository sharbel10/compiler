package ast;

public class HtmlAndAngularNode extends ASTNode {
    private ASTNode content;

    public HtmlAndAngularNode(ASTNode content) {
        this.content = content;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "HtmlAndAngularNode { content: " + (content != null ? content.toString() : "Unknown") + " }";
    }
}
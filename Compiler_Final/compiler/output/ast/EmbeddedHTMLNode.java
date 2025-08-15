package ast;

public class EmbeddedHTMLNode extends ASTNode {
    private String html;  // Holds the embedded HTML code

    public EmbeddedHTMLNode(String html) {
        this.html = html;
    }

    public String getHtml() {
        return html;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "EmbeddedHTML: " + html;
    }
}

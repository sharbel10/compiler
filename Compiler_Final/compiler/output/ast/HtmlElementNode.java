package ast;

public class HtmlElementNode extends ASTNode {
    private String htmlElement;  // Holds the HTML element

    public HtmlElementNode(String htmlElement) {
        this.htmlElement = htmlElement;
    }

    public String getHtmlElement() {
        return htmlElement;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "HtmlElement: " + htmlElement;
    }
}

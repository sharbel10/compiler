package ast;

public class TextNode extends ASTNode {
    private String text;  // Holds text value

    public TextNode(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "Text: " + text;
    }
}

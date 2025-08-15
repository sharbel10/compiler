package ast;

public class SelectorNode extends ASTNode {
    private String selector;  // Holds the selector value

    public SelectorNode(String selector) {
        this.selector = selector;
    }

    public String getSelector() {
        return selector;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "Selector: " + selector;
    }
}

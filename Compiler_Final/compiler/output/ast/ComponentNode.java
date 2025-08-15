package ast;

public class ComponentNode extends ASTNode {
    private String selector;
    private boolean standalone;
    private String template;

    public ComponentNode(String selector, boolean standalone, String template) {
        this.selector = selector;
        this.standalone = standalone;
        this.template = template;
    }

    public String getSelector() {
        return selector;
    }

    public boolean isStandalone() {
        return standalone;
    }

    public String getTemplate() {
        return template;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "Component { selector: " + selector + ", standalone: " + standalone + ", template: " + template + " }";
    }
}

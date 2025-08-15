package ast;

public class TemplateNode extends ASTNode {
    private String template;  // Holds the template value

    public TemplateNode(String template) {
        this.template = template;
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
        return "Template: " + template;
    }
}

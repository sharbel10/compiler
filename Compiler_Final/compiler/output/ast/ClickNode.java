package ast;

public class ClickNode extends ASTNode {
    private String event;
    private String handler;

    public ClickNode(String event, String handler) {
        this.event = event;
        this.handler = handler;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "ClickNode { event: " + event + ", handler: " + handler + " }";
    }
}
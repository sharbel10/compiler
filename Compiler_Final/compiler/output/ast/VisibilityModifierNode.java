package ast;

public class VisibilityModifierNode extends ASTNode {
    private String modifier;

    public VisibilityModifierNode(String modifier) {
        this.modifier = modifier;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "VisibilityModifierNode { modifier: " + modifier + " }";
    }
}

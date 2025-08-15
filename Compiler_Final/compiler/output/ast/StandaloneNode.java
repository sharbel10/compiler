package ast;

public class StandaloneNode extends ASTNode {
    private boolean standalone;  // Indicates whether the component is standalone

    public StandaloneNode(boolean standalone) {
        this.standalone = standalone;
    }

    public boolean isStandalone() {
        return standalone;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "Standalone: " + standalone;
    }
}

package ast;

import java.util.List;

public class PureHtmlNode extends ASTNode {
    private List<ASTNode> elements;

    public PureHtmlNode(List<ASTNode> elements) {
        this.elements = elements;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "PureHtmlNode { elements: " + elements + " }";
    }
}
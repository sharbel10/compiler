package ast;

import java.util.List;

public class StyleNode extends ASTNode {
    private String property;
    private String value;
    private List<ASTNode> content;

    public StyleNode(String property, String value, List<ASTNode> content) {
        this.property = property;
        this.value = value;
        this.content = content;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "StyleNode { property: " + property + ", value: " + value + ", content: " + content + " }";
    }
}
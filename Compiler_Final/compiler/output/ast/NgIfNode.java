package ast;

import java.util.List;

public class NgIfNode extends ASTNode {
    private String condition;
    private List<ASTNode> content;

    public NgIfNode(String condition, List<ASTNode> content) {
        this.condition = condition;
        this.content = content;
    }

    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "NgIfNode { condition: " + condition + ", content: " + content + " }";
    }
}
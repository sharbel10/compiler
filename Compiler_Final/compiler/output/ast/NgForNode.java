package ast;

import java.util.List;

public class NgForNode extends ASTNode {
    private String expression;
    private List<ASTNode> content;

    public NgForNode(String expression, List<ASTNode> content) {
        this.expression = expression;
        this.content = content;
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    public String toString() {
        return "NgForNode { expression: " + expression + ", content: " + content + " }";
    }
}
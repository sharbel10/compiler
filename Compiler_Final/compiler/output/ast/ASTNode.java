package ast;

import java.util.ArrayList;
import java.util.List;

public abstract class ASTNode {
    private ASTNode parent;
    private final List<ASTNode> children = new ArrayList<>();

    public ASTNode getParent() { return parent; }
    public List<ASTNode> getChildren() { return children; }

    public void addChild(ASTNode child) {
        if (child != null) {
            child.parent = this;
            children.add(child);
        }
    }
    public void addChildren(List<? extends ASTNode> list) {
        if (list != null) for (ASTNode c : list) addChild(c);
    }

    /** مهم: حتى تشتغل @Override في كل Node */
    public abstract void accept(ASTVisitor visitor);
}

package symboltable;

import ast.ASTNode;

public class AstViewFactory {

    public enum Mode { GENERIC, NODES }

    public interface View {
        String suggestedFileName();
        String renderTs();
        String selector();
    }

    public static View fromAst(ASTNode root, Mode mode) {
        AstExtractor.Descriptor d = AstExtractor.extract(root);
        return fromDescriptor(d, mode);
    }

    public static View fromDescriptor(AstExtractor.Descriptor d, Mode mode) {
        if (mode == Mode.NODES) {
            return new NodesView(d);  // يستعمل الكونستركتر الجديد
        } else {
            return new GenericView(d);
        }
    }
}

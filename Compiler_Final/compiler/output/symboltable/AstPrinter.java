package symboltable;

import ast.ASTNode;

import java.lang.reflect.Method;
import java.util.List;

public final class AstPrinter {
    private AstPrinter() {}

    @SuppressWarnings("unchecked")
    private static List<ASTNode> children(ASTNode n) {
        try {
            Method m = n.getClass().getMethod("getChildren");
            Object r = m.invoke(n);
            if (r instanceof List<?>) return (List<ASTNode>) r;
        } catch (Throwable ignore) {}
        return List.of();
    }

    public static void printIndented(ASTNode root) {
        printRec(root, 0);
    }

    private static void printRec(ASTNode n, int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + n.getClass().getSimpleName());
        for (ASTNode c : children(n)) printRec(c, depth + 1);
    }
}

// ComponentFileSaver.java
package symboltable;

import java.nio.file.*;
import java.util.Map;

import static java.nio.charset.StandardCharsets.UTF_8;

public class ComponentFileSaver {

    // للأنماط القديمة (ملف واحد)
    public static void saveSingle(AstViewFactory.View view, Path outDir) throws Exception {
        Files.createDirectories(outDir);
        Files.writeString(outDir.resolve(view.suggestedFileName()), view.renderTs(), UTF_8);
    }

    // NodesView: يكتب .nodes.html / .nodes.css / .nodes.ts
    public static void saveNodes(NodesView view, Path outDir) throws Exception {
        Files.createDirectories(outDir);
        for (Map.Entry<String,String> e : view.renderAllFiles().entrySet()) {
            Files.writeString(outDir.resolve(e.getKey()), e.getValue(), UTF_8);
        }
    }

    // ميثود مريح: يقرر تلقائياً
    public static void save(AstViewFactory.View view, Path outDir) throws Exception {
        if (view instanceof NodesView nv) saveNodes(nv, outDir);
        else saveSingle(view, outDir);
    }
}

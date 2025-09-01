package symboltable;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * NodesView: يخرج 3 ملفات:
 * - <Base>.nodes.ts       : كومبوننت Standalone يعرض الدامبات كنص عبر [innerText]
 * - <Base>.nodes.txt      : HTML Nodes dump (نصي)
 * - <Base>.nodes.css.txt  : CSS Nodes dump (نصي) مُجمّع من inline styles
 */
public class NodesView implements AstViewFactory.View {

    private AstExtractor.Descriptor d;           // descriptor الممرّر من الـ Factory
    private final List<String> inlineStyles = new ArrayList<>();

    public NodesView() {}                         // للتوافق إن تم إنشاؤه بلا معاملات
    public NodesView(AstExtractor.Descriptor d) { this.d = d; }
    public void setDescriptor(AstExtractor.Descriptor d) { this.d = d; }

    /* ========= واجهة View المطلوبة ========= */
    @Override
    public String suggestedFileName() {
        return baseName() + ".nodes.ts";
    }

    @Override
    public String selector() {
        // لاحقة -nodes لتمييزه عن الكومبوننت الأصلي
        String sel = (d != null && d.selector != null && !d.selector.isBlank())
                ? d.selector : "app-component";
        return sel;
    }

    @Override
    public String renderTs() {
        String htmlDump = buildHtmlDump();
        String cssDump  = buildCssDump();
        return buildNodesTs(htmlDump, cssDump);
    }

    /* ========= أسماء ملفات الدامبات ========= */
    public String htmlNodesFileName() { return baseName() + ".nodes.txt"; }
    public String cssNodesFileName()  { return baseName() + ".nodes.css.txt"; }
    public String tsNodesFileName()   { return baseName() + ".nodes.ts"; }

    /** لتسهيل الكتابة دفعة واحدة (Main/Saver) */
    public Map<String,String> renderAllFiles() {
        Map<String,String> out = new LinkedHashMap<>();
        String html = buildHtmlDump();
        String css  = buildCssDump();
        String ts   = buildNodesTs(html, css);
        out.put(tsNodesFileName(),   ts + "\n");
        out.put(htmlNodesFileName(), "// NODE DUMP — not an Angular template\n" + html + "\n");
        out.put(cssNodesFileName(),  "// NODE DUMP — extracted inline styles (not used at runtime)\n" + css + "\n");
        return out;
    }

    /* ========= البناء الفعلي للمخرجات ========= */

    /** HTML dump بسيط: نحفظ التمبليت ككتلة نص داخل HtmlDocument */
    private String buildHtmlDump() {
        String tpl = (d != null && d.template != null) ? d.template : "";
        collectInlineStyles(tpl);

        StringBuilder sb = new StringBuilder();
        sb.append("HtmlDocument{\n\n");
        sb.append("HtmlElement{\n");
        sb.append("  tagName='<template>', htmlContents=\n");
        sb.append("    HtmlContent{ text='").append(escapeSingle(tpl.trim())).append("' }\n");
        sb.append("}\n\n");
        sb.append("}\n");
        return sb.toString();
    }

    /** CSS dump: قائمة بكل قيم style="...". إذا ما في، نكتب Placeholder */
    private String buildCssDump() {
        if (!inlineStyles.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("[\nCssContent{\n\n");
            int i = 1;
            for (String s : inlineStyles) {
                sb.append("/* inline #").append(i++).append(" */\n");
                sb.append(s).append("\n\n");
            }
            sb.append("}\n]\n/* ============================= */");
            return sb.toString();
        }
        return "[\nCssContent{\n\n/* Inline styles present in template; external CSS dump is empty. */\n\n}\n]\n/* ============================= */";
    }

    /** كومبوننت Standalone يعرض الدامبات كنص داخل <pre [innerText]> */
    private String buildNodesTs(String htmlDump, String cssDump) {
        String sel = (selector() + "-nodes").replaceAll("\\s+", "-");
        return ""
                + "import { Component } from '@angular/core';\n\n"
                + "@Component({\n"
                + "  selector: '" + sel + "',\n"
                + "  standalone: true,\n"
                + "  template: `\\n"
                + "    <style>\\n"
                + "      .nodes-dump{white-space:pre; font-family:ui-monospace,Consolas,monospace; font-size:12px; line-height:1.4;}\\n"
                + "      .nodes-title{margin:8px 0; font-weight:600;}\\n"
                + "    </style>\\n"
                + "    <div class=\\\"nodes-title\\\">HTML Nodes</div>\\n"
                + "    <pre class=\\\"nodes-dump\\\" [innerText]=\\\"htmlDump\\\"></pre>\\n"
                + "    <div class=\\\"nodes-title\\\">CSS Nodes</div>\\n"
                + "    <pre class=\\\"nodes-dump\\\" [innerText]=\\\"cssDump\\\"></pre>\\n"
                + "  `\n"
                + "})\n"
                + "export class " + baseName() + "Nodes {\n"
                + "  htmlDump = `" + backtickEscape(htmlDump) + "`;\n"
                + "  cssDump  = `" + backtickEscape(cssDump)  + "`;\n"
                + "}\n";
    }

    /* ========= Helpers ========= */

    private String baseName() {
        if (d != null && d.className != null && !d.className.isBlank()) return d.className;
        String sel = (d != null && d.selector != null ? d.selector : "Component").replaceAll("[^a-zA-Z0-9]", " ");
        StringBuilder p = new StringBuilder();
        for (String part : sel.split("\\s+")) if (!part.isBlank())
            p.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        return p.toString();
    }

    private static String escapeSingle(String s) { return s.replace("'", "\\'"); }
    private static String backtickEscape(String s) { return s.replace("`", "\\`"); }

    private void collectInlineStyles(String tpl) {
        inlineStyles.clear();
        if (tpl == null || tpl.isBlank()) return;
        Matcher m = Pattern.compile("\\sstyle\\s*=\\s*([\"'])(.*?)\\1", Pattern.DOTALL).matcher(tpl);
        while (m.find()) {
            String val = m.group(2);
            if (val != null && !val.isBlank()) inlineStyles.add(val.trim());
        }
    }
}

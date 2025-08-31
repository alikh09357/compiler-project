package AST;

import java.util.ArrayList;
import java.util.List;

public class HtmlNode extends ASTNode {
    private final String tagName;
    private final List<HtmlAttributeNode> attributes;
    private final List<HtmlNode> children;
    private final String textContent;
    private final boolean selfClosing;

    public HtmlNode(String tagName, List<HtmlAttributeNode> attributes, List<HtmlNode> children, String textContent, boolean selfClosing) {
        this.tagName = tagName;
        this.attributes = attributes != null ? attributes : new ArrayList<>();
        this.children = children != null ? children : new ArrayList<>();
        this.textContent = textContent;
        this.selfClosing = selfClosing;
    }

    // اختصار لإنشاء عنصر نصي فقط
    public static HtmlNode text(String content) {
        return new HtmlNode(null, null, null, content, false);
    }

    public boolean isSelfClosing() {
        return selfClosing;
    }

    @Override
    public String toString() {
        if (tagName != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("<").append(tagName);
            if (!attributes.isEmpty()) {
                sb.append(" ");
                for (int i = 0; i < attributes.size(); i++) {
                    sb.append(attributes.get(i));
                    if (i < attributes.size() - 1) sb.append(" ");
                }
            }
            if (selfClosing) {
                sb.append(" />");
            } else {
                sb.append(">\n");
                for (HtmlNode child : children) {
                    sb.append("  ").append(child.toString().replace("\n", "\n  ")).append("\n");
                }
                if (textContent != null) {
                    sb.append(textContent);
                }
                sb.append("</").append(tagName).append(">");
            }
            return sb.toString();
        } else {
            return textContent != null ? textContent : "";
        }
    }
}

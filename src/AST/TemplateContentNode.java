package AST;

import java.util.List;

public class TemplateContentNode extends ASTNode {
    private final List<HtmlNode> htmlNodes;

    public TemplateContentNode(List<HtmlNode> htmlNodes) {
        this.htmlNodes = htmlNodes;
    }

    public List<HtmlNode> getHtmlNodes() {
        return htmlNodes;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("TemplateContent:\n");
        for (HtmlNode node : htmlNodes) {
            sb.append(node.toString()).append("\n");
        }
        return sb.toString();
    }
}

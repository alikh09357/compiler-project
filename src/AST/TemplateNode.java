package AST;

import java.util.List;

public class TemplateNode extends ASTNode {
    private List<HtmlNode> htmlNodes;

    public TemplateNode(List<HtmlNode> htmlNodes) {
        this.htmlNodes = htmlNodes;
    }

    public List<HtmlNode> getHtmlNodes() {
        return htmlNodes;
    }

    @Override
    public String toString() {
        return htmlNodes.toString();
    }
}

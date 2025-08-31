package AST;

import java.util.List;

public class StylesNode extends ASTNode {
    private List<CssBlockNode> cssBlocks;

    public StylesNode(List<CssBlockNode> cssBlocks) {
        this.cssBlocks = cssBlocks;
    }

    public List<CssBlockNode> getCssBlocks() {
        return cssBlocks;
    }

    @Override
    public String toString() {
        return cssBlocks.toString();
    }
}

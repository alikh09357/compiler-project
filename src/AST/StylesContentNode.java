package AST;

import java.util.List;

public class StylesContentNode extends ASTNode {
    private final List<CssBlockNode> cssBlocks;

    public StylesContentNode(List<CssBlockNode> cssBlocks) {
        this.cssBlocks = cssBlocks;
    }

    public List<CssBlockNode> getCssBlocks() {
        return cssBlocks;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("StylesContent:\n");
        for (CssBlockNode block : cssBlocks) {
            sb.append(block.toString()).append("\n");
        }
        return sb.toString();
    }
}
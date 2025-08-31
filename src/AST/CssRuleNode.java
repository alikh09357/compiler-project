package AST;

import java.util.List;

public class CssRuleNode extends ASTNode {
    private final List<String> selectors; // مثل "input, textarea"
    private final List<CssDeclarationNode> declarations;

    public CssRuleNode(List<String> selectors, List<CssDeclarationNode> declarations) {
        this.selectors = selectors;
        this.declarations = declarations;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.join(", ", selectors)).append(" {\n");
        for (CssDeclarationNode decl : declarations) {
            sb.append("  ").append(decl.toString()).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
}

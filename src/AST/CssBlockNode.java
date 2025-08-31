package AST;

import java.util.List;

public class CssBlockNode extends ASTNode {
    private final List<String> selectors;
    private final List<DeclarationNode> declarations;

    public CssBlockNode(List<String> selectors, List<DeclarationNode> declarations) {
        this.selectors = selectors;
        this.declarations = declarations;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(String.join(", ", selectors)).append(" {\n");
        for (DeclarationNode decl : declarations) {
            sb.append("  ").append(decl.toString()).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
}

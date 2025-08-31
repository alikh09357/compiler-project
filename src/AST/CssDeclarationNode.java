package AST;

public class CssDeclarationNode extends ASTNode {
    private final String property;
    private final String value;

    public CssDeclarationNode(String property, String value) {
        this.property = property;
        this.value = value;
    }

    @Override
    public String toString() {
        return property + ": " + value + ";";
    }
}

package AST;

public class DeclarationNode extends ASTNode {
    private final String property;
    private final String value;

    public DeclarationNode(String property, String value) {
        this.property = property;
        this.value = value;
    }

    @Override
    public String toString() {
        return property + ": " + value + ";";
    }
}
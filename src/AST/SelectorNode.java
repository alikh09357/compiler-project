package AST;

public class SelectorNode extends ASTNode {
    private String value;

    public SelectorNode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}

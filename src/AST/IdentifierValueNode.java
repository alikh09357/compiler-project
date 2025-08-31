package AST;

public class IdentifierValueNode extends ValueNode {
    private final String name;

    public IdentifierValueNode(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Identifier: " + name;
    }
}

package AST;

public class StringValueNode extends ValueNode {
    private final String value;

    public StringValueNode(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "String: \"" + value + "\"";
    }
}

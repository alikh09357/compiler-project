package AST;

public class NumberValueNode extends ValueNode {
    private final String value;

    public NumberValueNode(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Number: " + value;
    }
}

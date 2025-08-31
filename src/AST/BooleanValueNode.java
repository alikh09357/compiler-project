package AST;

public class BooleanValueNode extends ValueNode {
    private final boolean value;

    public BooleanValueNode(boolean value) {
        this.value = value;
    }

    public boolean getValue() {
        return value;
    }

    public String toString() {
        return Boolean.toString(value);
    }
}

package AST;

import java.util.List;

public class ArrayValueNode extends ValueNode {
    private final List<ValueNode> elements;

    public ArrayValueNode(List<ValueNode> elements) {
        this.elements = elements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Array:[\n");
        for (ValueNode e : elements) {
            sb.append("  ").append(e.toString()).append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}

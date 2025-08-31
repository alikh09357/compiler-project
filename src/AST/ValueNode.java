package AST;

import java.util.ArrayList;
import java.util.List;

public abstract class ValueNode extends ASTNode {
    public abstract String toString();
}


class ArrayLiteralNode extends ValueNode {
    private final List<ValueNode> elements;

    public ArrayLiteralNode(List<ValueNode> elements) {
        this.elements = (elements != null) ? elements : new ArrayList<>();
    }

    public List<ValueNode> getElements() {
        return elements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ArrayLiteral [\n");
        for (ValueNode e : elements) {
            sb.append("  ").append(e).append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}


class TupleValueNode extends ValueNode {
    private final List<ValueNode> elements;

    public TupleValueNode(List<ValueNode> elements) {
        this.elements = (elements != null) ? elements : new ArrayList<>();
    }

    public List<ValueNode> getElements() {
        return elements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("TupleValue [\n");
        for (ValueNode v : elements) {
            sb.append("  ").append(v).append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}
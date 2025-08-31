package AST;

import java.util.ArrayList;
import java.util.List;

class TupleTypeNode {
    private final List<TypeNode> elementTypes;

    public TupleTypeNode(List<TypeNode> elementTypes) {
        this.elementTypes = (elementTypes != null) ? elementTypes : new ArrayList<>();
    }

    public List<TypeNode> getElementTypes() {
        return elementTypes;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("TupleType [\n");
        for (TypeNode t : elementTypes) {
            sb.append("  ").append(t).append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}
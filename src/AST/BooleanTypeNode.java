package AST;


public class BooleanTypeNode extends TypeNode {
    @Override
    public String getTypeName() {
        return "boolean";
    }

    @Override
    public String toString() {
        return "BooleanType";
    }
}
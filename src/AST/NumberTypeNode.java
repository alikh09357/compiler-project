package AST;

public class NumberTypeNode extends TypeNode {
    @Override
    public String getTypeName() {
        return "number";
    }

    @Override
    public String toString() {
        return "NumberType";
    }
}

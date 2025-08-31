package AST;
public class AnyTypeNode extends TypeNode {
    @Override
    public String getTypeName() {
        return "any";
    }

    @Override
    public String toString() {
        return "AnyType";
    }
}
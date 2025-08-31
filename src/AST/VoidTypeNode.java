package AST;
public class VoidTypeNode extends TypeNode {
    @Override
    public String getTypeName() {
        return "void";
    }

    @Override
    public String toString() {
        return "VoidType";
    }
}
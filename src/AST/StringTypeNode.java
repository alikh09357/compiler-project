package AST;
public class StringTypeNode extends TypeNode {
    @Override
    public String getTypeName() {
        return "string";
    }

    @Override
    public String toString() {
        return "StringType";
    }
}
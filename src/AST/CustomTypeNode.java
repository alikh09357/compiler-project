package AST;
public class CustomTypeNode extends TypeNode {
    private final String name;

    public CustomTypeNode(String name) {
        this.name = name;
    }

    @Override
    public String getTypeName() {
        return name;
    }

    @Override
    public String toString() {
        return "CustomType: " + name;
    }
}

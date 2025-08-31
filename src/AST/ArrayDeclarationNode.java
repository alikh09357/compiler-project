package AST;


public final class ArrayDeclarationNode extends StatementNode {
    private final String kind;        // "var" | "let" | "const"
    private final String name;        // اسم المتغير
    private final TypeNode elementType; // نوع العناصر داخل Array<T>
    private final ArrayLiteralNode initializer; // القيمة الابتدائية [..]

    public ArrayDeclarationNode(String kind, String name, TypeNode elementType, ArrayLiteralNode initializer) {
        this.kind = kind;
        this.name = name;
        this.elementType = elementType;
        this.initializer = initializer;
    }

    public String getKind() { return kind; }
    public String getName() { return name; }
    public TypeNode getElementType() { return elementType; }
    public ArrayLiteralNode getInitializer() { return initializer; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ArrayDeclaration\n");
        sb.append("  kind: ").append(kind).append("\n");
        sb.append("  name: ").append(name).append("\n");
        sb.append("  elementType: ").append(elementType).append("\n");
        sb.append("  initializer: ").append(initializer).append("\n");
        return sb.toString();
    }
}

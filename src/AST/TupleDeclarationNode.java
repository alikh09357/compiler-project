package AST;
class TupleDeclarationNode extends StatementNode {
    private final String kind; // var | let | const
    private final String name;
    private final TupleTypeNode type;
    private final TupleValueNode value;

    public TupleDeclarationNode(String kind, String name, TupleTypeNode type, TupleValueNode value) {
        this.kind = kind;
        this.name = name;
        this.type = type;
        this.value = value;
    }

    public String getKind() { return kind; }
    public String getName() { return name; }
    public TupleTypeNode getType() { return type; }
    public TupleValueNode getValue() { return value; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("TupleDeclaration\n");
        sb.append("  kind: ").append(kind).append("\n");
        sb.append("  name: ").append(name).append("\n");
        sb.append("  type: ").append(type).append("\n");
        sb.append("  value: ").append(value).append("\n");
        return sb.toString();
    }
}
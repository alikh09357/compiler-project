package AST;

public abstract class VariableDeclarationNode {
    protected final String kind;   // VAR | LET | CONST
    protected final String name;   // اسم المتغير

    public VariableDeclarationNode(String kind, String name) {
        this.kind = kind;
        this.name = name;
    }

    public String getKind() { return kind; }
    public String getName() { return name; }

    @Override
    public abstract String toString();
}


class VarTypedDeclNode extends VariableDeclarationNode {
    private final TypeNode type;          // نوع المتغير
    private final ValueNode initialValue; // قيمة ابتدائية اختيارية

    public VarTypedDeclNode(String kind, String name, TypeNode type, ValueNode initialValue) {
        super(kind, name);
        this.type = type;
        this.initialValue = initialValue;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("VarTypedDecl\n");
        sb.append("  kind: ").append(kind).append("\n");
        sb.append("  name: ").append(name).append("\n");
        sb.append("  type: ").append(type).append("\n");
        if (initialValue != null)
            sb.append("  init: ").append(initialValue).append("\n");
        return sb.toString();
    }
}
class VarArrowFuncDeclNode extends VariableDeclarationNode {
    private final ArrowFunctionExpressionNode arrowFunc;

    public VarArrowFuncDeclNode(String kind, String name, ArrowFunctionExpressionNode arrowFunc) {
        super(kind, name);
        this.arrowFunc = arrowFunc;
    }

    @Override
    public String toString() {
        return "VarArrowFuncDecl\n" +
                "  kind: " + kind + "\n" +
                "  name: " + name + "\n" +
                "  arrowFunc: " + arrowFunc + "\n";
    }
}

class VarExpressionDeclNode extends VariableDeclarationNode {
    private final ExpressionNode expression;

    public VarExpressionDeclNode(String kind, String name, ExpressionNode expression) {
        super(kind, name);
        this.expression = expression;
    }

    @Override
    public String toString() {
        return "VarExpressionDecl\n" +
                "  kind: " + kind + "\n" +
                "  name: " + name + "\n" +
                "  expr: " + expression + "\n";
    }
}


class VarFuncDeclNode extends VariableDeclarationNode {
    private final FunctionDeclarationNode function;

    public VarFuncDeclNode(String kind, String name, FunctionDeclarationNode function) {
        super(kind, name);
        this.function = function;
    }

    @Override
    public String toString() {
        return "VarFuncDecl\n" +
                "  kind: " + kind + "\n" +
                "  name: " + name + "\n" +
                "  function: " + function + "\n";
    }
}

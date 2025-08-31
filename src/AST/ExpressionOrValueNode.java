package AST;


public abstract class ExpressionOrValueNode {
}

class WrappedExpressionNode extends ExpressionOrValueNode {
    private final ExpressionNode expr;

    public WrappedExpressionNode(ExpressionNode expr) {
        this.expr = expr;
    }

    @Override
    public String toString() {
        return expr.toString();
    }
}

 class WrappedValueNode extends ExpressionOrValueNode {
    private final ValueNode value;

    public WrappedValueNode(ValueNode value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

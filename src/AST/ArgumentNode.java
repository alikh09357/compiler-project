package AST;



public final class ArgumentNode {
    // القاعدة: argument : expression | object | array ;
    private final ExpressionNode expression;        // إذا كانت argument = expression
    private final ObjectLiteralNode objectLiteral;  // إذا كانت argument = object
    private final ArrayExpressionNode arrayLiteral; // إذا كانت argument = array

    private ArgumentNode(ExpressionNode e, ObjectLiteralNode o, ArrayExpressionNode a) {
        this.expression = e; this.objectLiteral = o; this.arrayLiteral = a;
    }

    public static ArgumentNode ofExpression(ExpressionNode e) {
        return new ArgumentNode(e, null, null);
    }
    public static ArgumentNode ofObject(ObjectLiteralNode o) {
        return new ArgumentNode(null, o, null);
    }
    public static ArgumentNode ofArray(ArrayExpressionNode a) {
        return new ArgumentNode(null, null, a);
    }

    @Override
    public String toString() {
        if (expression != null) return expression.toString();
        if (objectLiteral != null) return objectLiteral.toString();
        if (arrayLiteral != null) return arrayLiteral.toString();
        return "/* empty-arg */";
    }
}

package AST;

public abstract class RightHandNode {

}
 class RightHandExpressionNode extends RightHandNode {
    private final ExpressionNode expression;

    public RightHandExpressionNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public String toString() {
        return "Expression: " + expression;
    }
}

class RightHandObjectNode extends RightHandNode {
    private final ObjectLiteralNode object;

    public RightHandObjectNode(ObjectLiteralNode object) {
        this.object = object;
    }

    public ObjectLiteralNode getObject() {
        return object;
    }

    @Override
    public String toString() {
        return "ObjectLiteral: " + object;
    }
}
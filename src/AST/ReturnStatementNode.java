package AST;




class ReturnStatementNode extends StatementNode {
    private final boolean hasReturnKeyword;  // هل كان فيه RETURN أم لا
    private final ExpressionNode expression; // قد يكون null إذا ما في قيمة

    public ReturnStatementNode(boolean hasReturnKeyword, ExpressionNode expression) {
        this.hasReturnKeyword = hasReturnKeyword;
        this.expression = expression;
    }

    public boolean hasReturnKeyword() {
        return hasReturnKeyword;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ReturnStatement\n");
        sb.append("  hasReturn: ").append(hasReturnKeyword).append("\n");
        if (expression != null) {
            sb.append("  expression: ").append(expression.toString()).append("\n");
        } else {
            sb.append("  expression: null\n");
        }
        return sb.toString();
    }
}
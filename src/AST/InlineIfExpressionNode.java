package AST;

// InlineIfExpressionNode
public class InlineIfExpressionNode extends ExpressionNode {
    private ExpressionNode condition;
    private ExpressionNode thenBranch;
    private ExpressionNode elseBranch;

    public InlineIfExpressionNode(ExpressionNode condition, ExpressionNode thenBranch, ExpressionNode elseBranch) {
        this.condition = condition;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }

    @Override
    public String toString() {
        return "(" + condition + " ? " + thenBranch + " : " + elseBranch + ")";
    }
}

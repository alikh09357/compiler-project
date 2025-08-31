package AST;

public class AssignmentStatementNode extends StatementNode {
    private final ExpressionNode left;
    private final RightHandNode right;

    public AssignmentStatementNode(ExpressionNode left, RightHandNode right) {
        this.left = left;
        this.right = right;
    }

    public ExpressionNode getLeft() {
        return left;
    }

    public RightHandNode getRight() {
        return right;
    }

    @Override
    public String toString() {
        return "AssignmentStatement:\n"
                + "  Left: " + left + "\n"
                + "  Right: " + right + "\n";
    }
}


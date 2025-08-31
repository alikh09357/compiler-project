package AST;


public class NavigateCallNode extends StatementNode {
    private final boolean hasThis;
    private final String targetIdentifier;
    private final ExpressionOrValueNode argument;

    public NavigateCallNode(boolean hasThis, String targetIdentifier, ExpressionOrValueNode argument) {
        this.hasThis = hasThis;
        this.targetIdentifier = targetIdentifier;
        this.argument = argument;
    }

    public boolean hasThis() {
        return hasThis;
    }

    public String getTargetIdentifier() {
        return targetIdentifier;
    }

    public ExpressionOrValueNode getArgument() {
        return argument;
    }

    @Override
    public String toString() {
        return "NavigateCall: " +
                (hasThis ? "this." : "") +
                targetIdentifier + ".navigate(" + argument + ")";
    }
}

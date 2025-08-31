package AST;

// FunctionCallExpressionNode
public class FunctionCallExpressionNode extends ExpressionNode {
    private String functionName;
    private java.util.List<ExpressionNode> arguments;

    public FunctionCallExpressionNode(String functionName, java.util.List<ExpressionNode> arguments) {
        this.functionName = functionName;
        this.arguments = arguments;
    }

    @Override
    public String toString() {
        return functionName + "(" + arguments + ")";
    }
}

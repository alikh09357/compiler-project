package AST;

// NumberExpressionNode
public class NumberExpressionNode extends ExpressionNode {
    private String number;

    public NumberExpressionNode(String number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return number;
    }
}

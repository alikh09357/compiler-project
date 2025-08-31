package AST;

public class StringExpressionNode extends ExpressionNode {
    private String value;

    public StringExpressionNode(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return " + value + ";
    }
}

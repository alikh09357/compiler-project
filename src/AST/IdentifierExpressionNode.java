package AST;

// IdentifierExpressionNode
public class IdentifierExpressionNode extends ExpressionNode {
    private String name;
    private ExpressionNode index;

    public IdentifierExpressionNode(String name, ExpressionNode index) {
        this.name = name;
        this.index = index;
    }

    @Override
    public String toString() {
        if (index != null) {
            return name + "[" + index + "]";
        }
        return name;
    }
}

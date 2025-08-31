package AST;

// ThisAccessExpressionNode
public class ThisAccessExpressionNode extends ExpressionNode {
    private String base;
    private java.util.List<String> chain;

    public ThisAccessExpressionNode(String base, java.util.List<String> chain) {
        this.base = base;
        this.chain = chain;
    }

    @Override
    public String toString() {
        return "this." + String.join(".", chain);
    }
}

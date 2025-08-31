package AST;


import java.util.List;

public class StatementBlockNode extends ASTNode {
    private final List<StatementNode> statements;

    public StatementBlockNode(List<StatementNode> statements) {
        this.statements = statements;
    }

    public List<StatementNode> getStatements() {
        return statements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Block\n");
        for (StatementNode stmt : statements) {
            for (String line : stmt.toString().split("\n")) {
                sb.append("  ").append(line).append("\n");
            }
        }
        return sb.toString();
    }
}

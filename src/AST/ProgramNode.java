// AST/ProgramNode.java
package AST;

import java.util.ArrayList;
import java.util.List;

public class ProgramNode extends ASTNode {
    private final List<ASTNode> statements = new ArrayList<>();

    public void addStatement(ASTNode stmt) {
        if (stmt != null) statements.add(stmt);
    }

    public List<ASTNode> getStatements() {
        return statements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Program:\n");
        for (ASTNode s : statements) {
            sb.append("  ").append(s.toString().replace("\n", "\n  ")).append("\n");
        }
        return sb.toString();
    }
}

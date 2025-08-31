package AST;

import java.util.List;

public class FunctionDeclarationNode extends ASTNode {
    private String name;
    private List<ParameterNode> parameters;
    private String returnType; // يمكن استبدالها بـ TypeNode لاحقًا
    private List<ASTNode> bodyStatements;

    public FunctionDeclarationNode(String name,
                                   List<ParameterNode> parameters,
                                   String returnType,
                                   List<ASTNode> bodyStatements) {
        this.name = name;
        this.parameters = parameters;
        this.returnType = returnType;
        this.bodyStatements = bodyStatements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("function " + name + "(");
        if (parameters != null) {
            for (int i = 0; i < parameters.size(); i++) {
                sb.append(parameters.get(i));
                if (i < parameters.size() - 1) sb.append(", ");
            }
        }
        sb.append(")");

        if (returnType != null) {
            sb.append(": ").append(returnType);
        }

        sb.append(" {\n");
        if (bodyStatements != null) {
            for (ASTNode stmt : bodyStatements) {
                sb.append("  ").append(stmt.toString()).append("\n");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}

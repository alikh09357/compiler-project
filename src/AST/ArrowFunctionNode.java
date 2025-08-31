package AST;

import java.util.List;

public class ArrowFunctionNode extends ASTNode {
    private final List<ParameterNode> parameters;
    private final String body; // كبداية نخليه String، ممكن نطوره لاحقاً لـ BlockNode أو ExpressionNode
    private final TypeNode returnType;

    public ArrowFunctionNode(List<ParameterNode> parameters, String body, TypeNode returnType) {
        this.parameters = parameters;
        this.body = body;
        this.returnType = returnType;
    }

    public List<ParameterNode> getParameters() {
        return parameters;
    }

    public String getBody() {
        return body;
    }

    public TypeNode getReturnType() {
        return returnType;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ArrowFunction:\n");
        if (!parameters.isEmpty()) {
            sb.append("Parameters:\n");
            for (ParameterNode p : parameters) {
                sb.append("  ").append(p.toString()).append("\n");
            }
        }
        if (returnType != null) {
            sb.append("ReturnType: ").append(returnType.toString()).append("\n");
        }
        sb.append("Body:\n  ").append(body).append("\n");
        return sb.toString();
    }
}

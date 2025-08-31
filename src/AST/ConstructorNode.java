package AST;

import java.util.List;

public class ConstructorNode extends ClassMemberNode {
    private List<ParameterNode> parameters;
    private List<ASTNode> bodyStatements;

    public ConstructorNode(List<ParameterNode> parameters, List<ASTNode> bodyStatements) {
        this.parameters = parameters;
        this.bodyStatements = bodyStatements;
    }

    @Override
    public String toString() {
        return "Constructor(\n  parameters=" + parameters + ",\n  body=" + bodyStatements + "\n)";
    }
}

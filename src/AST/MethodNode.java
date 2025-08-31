package AST;

import java.util.List;

public class MethodNode extends ClassMemberNode {
    private String name;
    private List<ParameterNode> parameters;
    private String returnType;
    private List<ASTNode> bodyStatements;

    public MethodNode(String name, List<ParameterNode> parameters, String returnType, List<ASTNode> bodyStatements) {
        this.name = name;
        this.parameters = parameters;
        this.returnType = returnType;
        this.bodyStatements = bodyStatements;
    }

    @Override
    public String toString() {
        return "Method " + name + "(\n  parameters=" + parameters +
                ",\n  returnType=" + returnType +
                ",\n  body=" + bodyStatements + "\n)";
    }
}

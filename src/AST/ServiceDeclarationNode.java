package AST;

public class ServiceDeclarationNode extends ASTNode {
    private final ServiceBodyNode body;

    public ServiceDeclarationNode(ServiceBodyNode body) {
        this.body = body;
    }

    public ServiceBodyNode getBody() { return body; }

    @Override
    public String toString() {
        return "Injectable\n"
                + (body == null ? "  (no body)" : "  " + body.toString().replace("\n", "\n  "));
    }
}

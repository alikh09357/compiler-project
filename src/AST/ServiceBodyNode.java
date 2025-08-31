package AST;



public class ServiceBodyNode extends ASTNode {
    private final ServicePropertyNode property;

    public ServiceBodyNode(ServicePropertyNode property) {
        this.property = property;
    }

    public ServicePropertyNode getProperty() { return property; }

    @Override
    public String toString() {
        return "ServiceBody\n"
                + (property == null ? "  (no property)" : "  " + property.toString().replace("\n", "\n  "));
    }
}

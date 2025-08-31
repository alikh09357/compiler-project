package AST;

public class ObjectValueNode extends ValueNode {
    private final ObjectDeclarationNode object;

    public ObjectValueNode(ObjectDeclarationNode object) {
        this.object = object;
    }

    @Override
    public String toString() {
        return object.toString();
    }
}

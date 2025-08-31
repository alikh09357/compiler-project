package AST;

public class PropertyNode extends ClassMemberNode {
    private String modifier; // public/private/static
    private String name;
    private TypeNode type;
    private boolean isArray;
    private ASTNode value; // expression or value
    private ObjectDeclarationNode objectDeclaration; // إن كانت خاصية object

    public PropertyNode(String modifier, String name, TypeNode type, boolean isArray, ASTNode value) {
        this.modifier = modifier;
        this.name = name;
        this.type = type;
        this.isArray = isArray;
        this.value = value;
    }

    public PropertyNode(ObjectDeclarationNode objectDeclaration) {
        this.objectDeclaration = objectDeclaration;
    }

    public PropertyNode(String name, TypeNode type, ASTNode value, boolean isArray, String modifier) {
        this.name = name;
        this.type = type;
        this.value = value;
        this.isArray = isArray;
        this.modifier = modifier;
    }

    @Override
    public String toString() {
        if (objectDeclaration != null) {
            return "Property: " + objectDeclaration.toString();
        }
        return "Property: " + (modifier != null ? modifier + " " : "") +
                name + ": " + type + (isArray ? "[]" : "") +
                (value != null ? " = " + value.toString() : "");
    }
}

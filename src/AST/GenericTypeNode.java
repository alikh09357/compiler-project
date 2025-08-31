package AST;

import java.util.List;

public class GenericTypeNode extends TypeNode {
    private final String baseType;
    private final List<TypeNode> typeParameters;
    private final boolean isArray;

    public GenericTypeNode(String baseType, List<TypeNode> typeParameters, boolean isArray) {
        this.baseType = baseType;
        this.typeParameters = typeParameters;
        this.isArray = isArray;
    }

    public String getBaseType() {
        return baseType;
    }

    public List<TypeNode> getTypeParameters() {
        return typeParameters;
    }

    public boolean isArray() {
        return isArray;
    }

    @Override
    public String getTypeName() {
        return baseType;
    }

    @Override
    public String toString() {
        return "GenericType: " + baseType + "<" + typeParameters + ">" + (isArray ? "[]" : "");
    }
}
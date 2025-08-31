package AST;

import java.util.List;

public class ObjectDeclarationNode extends ASTNode {
    private String name;
    private String className;
    private List<String> typeArguments; // مثلاً any[] أو string | number
    private List<ValueNode> constructorArgs; // القيم الممررة داخل ()


    public ObjectDeclarationNode(String name, String className, List<String> typeArguments, List<ValueNode> constructorArgs) {
        this.name = name;
        this.className = className;
        this.typeArguments = typeArguments;
        this.constructorArgs = constructorArgs;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("const " + name + " = new " + className);


        if (typeArguments != null && !typeArguments.isEmpty()) {
            sb.append("<");
            for (int i = 0; i < typeArguments.size(); i++) {
                sb.append(typeArguments.get(i));
                if (i < typeArguments.size() - 1) sb.append(", ");
            }
            sb.append(">");
        }


        sb.append("(");
        if (constructorArgs != null) {
            for (int i = 0; i < constructorArgs.size(); i++) {
                sb.append(constructorArgs.get(i));
                if (i < constructorArgs.size() - 1) sb.append(", ");
            }
        }
        sb.append(");");


        return sb.toString();
    }
}
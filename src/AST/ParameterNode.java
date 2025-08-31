package AST;

public class ParameterNode extends ASTNode {
    private String name;
    private String type; // ممكن تطويره لاحقًا إلى TypeNode


    public ParameterNode(String name, String type) {
        this.name = name;
        this.type = type;
    }


    @Override
    public String toString() {
        if (type != null) {
            return name + ": " + type;
        }
        return name;
    }
}
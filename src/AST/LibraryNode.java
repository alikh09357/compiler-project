package AST;


public class LibraryNode extends ASTNode  {
    private String name;

    public LibraryNode(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Library: " + name;
    }
}

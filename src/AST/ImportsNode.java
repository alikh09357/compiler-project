package AST;

import java.util.List;

public class ImportsNode extends ASTNode {
    private List<ASTNode> elements;

    public ImportsNode(List<ASTNode> elements) {
        this.elements = elements;
    }

    public List<ASTNode> getElements() {
        return elements;
    }

    @Override
    public String toString() {
        return elements.toString();
    }
}

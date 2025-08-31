package AST;


import java.util.List;

public class ImportStatementNode extends ASTNode  {
    private final List<LibraryNode> libraries;
    private final String source; // مثل: '@angular/core' أو 'rxjs'

    public ImportStatementNode(List<LibraryNode> libraries, String source) {
        this.libraries = libraries;
        this.source = source;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Import Statement:\n");
        for (LibraryNode lib : libraries) {
            sb.append("  - ").append(lib).append("\n");
        }
        sb.append("From: ").append(source).append("\n");
        return sb.toString();
    }

    public List<LibraryNode> getLibraries() {
        return libraries;
    }

    public String getSource() {
        return source;
    }
}

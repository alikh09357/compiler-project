package AST;

import java.util.ArrayList;
import java.util.List;

public class ClassDeclarationNode extends ASTNode {
    private boolean isExported;
    private String className;
    private String superClass; // null if not exists
    private List<String> implementedInterfaces;
    private List<ClassMemberNode> classBody;

    public ClassDeclarationNode(String className, String superClass, List<String> implementedInterfaces,
                                List<ClassMemberNode> classBody, boolean isExported) {
        this.className = className;
        this.superClass = superClass;
        this.implementedInterfaces = implementedInterfaces != null ? implementedInterfaces : new ArrayList<>();
        this.classBody = classBody != null ? classBody : new ArrayList<>();
        this.isExported = isExported;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Class: ").append(className);
        if (isExported) sb.append(" (exported)");
        if (superClass != null) sb.append("\n  Extends: ").append(superClass);
        if (!implementedInterfaces.isEmpty()) {
            sb.append("\n  Implements: ").append(String.join(", ", implementedInterfaces));
        }
        sb.append("\n  Members:\n");
        for (ClassMemberNode member : classBody) {
            sb.append("    ").append(member.toString()).append("\n");
        }
        return sb.toString();
    }
}

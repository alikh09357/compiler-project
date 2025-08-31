package AST;




import java.util.ArrayList;
import java.util.List;

public final class EnumDeclarationNode extends StatementNode {
    private final String name;                 // IDENTIFIER
    private final List<EnumMemberNode> members;

    public EnumDeclarationNode(String name, List<EnumMemberNode> members) {
        this.name = name;
        this.members = (members != null) ? members : new ArrayList<>();
    }

    public String getName() { return name; }
    public List<EnumMemberNode> getMembers() { return members; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("EnumDeclaration\n");
        sb.append("  name: ").append(name).append("\n");
        sb.append("  members:\n");
        for (EnumMemberNode m : members) {
            sb.append("    ").append(m.toString()).append("\n");
        }
        return sb.toString();
    }
}

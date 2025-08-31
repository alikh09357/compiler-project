package AST;



import java.util.ArrayList;
import java.util.List;

public final class FunctionCallNode extends ExpressionNode {
    private final List<String> qualifier; // ["RouterModule"] أو ["obj","sub"]
    private final String name;            // اسم الدالة الأخيرة
    private final List<ArgumentNode> args = new ArrayList<>();

    public FunctionCallNode(List<String> qualifier, String name) {
        this.qualifier = qualifier == null ? List.of() : List.copyOf(qualifier);
        this.name = name;
    }

    public void addArg(ArgumentNode a) { args.add(a); }
    public List<String> getQualifier() { return qualifier; }
    public String getName() { return name; }
    public List<ArgumentNode> getArgs() { return args; }

    @Override
    public String toString() {
        String q = qualifier.isEmpty() ? "" : String.join(".", qualifier) + ".";
        StringBuilder as = new StringBuilder();
        for (int i=0;i<args.size();i++) {
            if (i>0) as.append(", ");
            as.append(args.get(i));
        }
        return q + name + "(" + as + ")";
    }
}

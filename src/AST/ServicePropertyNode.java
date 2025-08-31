package AST;

public class ServicePropertyNode extends ASTNode {
    // دائماً المفتاح ثابت حسب القاعدة: providedIn
    private final String key = "providedIn";
    // القيمة من STRING_LITERAL — نخزنها بدون علامات اقتباس
    private final String value; // مثال: root

    public ServicePropertyNode(String stringLiteralTokenText) {
        this.value = unquote(stringLiteralTokenText);
    }

    public String getKey() { return key; }
    public String getValue() { return value; }

    private static String unquote(String s) {
        if (s == null || s.length() < 2) return s;
        char first = s.charAt(0);
        char last  = s.charAt(s.length() - 1);
        if ((first == '\'' && last == '\'') || (first == '"' && last == '"')) {
            return s.substring(1, s.length() - 1);
        }
        return s;
    }

    @Override
    public String toString() {
        return "ServiceProperty\n"
                + "  " + key + ": " + value;
    }
}

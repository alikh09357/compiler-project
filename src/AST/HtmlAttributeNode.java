package AST;

public class HtmlAttributeNode {
    public enum AttributeType {
        BASIC, BRACKET, EVENT, NGIF, NGFOR, NGMODEL, FUNCTION, UNKNOWN
    }

    private final AttributeType type;
    private final String name;
    private final String value;

    public HtmlAttributeNode(AttributeType type, String name, String value) {
        this.type = type;
        this.name = name;
        this.value = value;
    }

    @Override
    public String toString() {
        return "[" + type + "] " + name + "=\"" + value + "\"";
    }
}

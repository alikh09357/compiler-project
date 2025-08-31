package AST;



public final class EnumMemberNode extends ASTNode {
    private final String name;     // IDENTIFIER
    private final String number;   // NUMBER كنص للحفاظ على الدقة (اختياري وقد يكون null)

    public EnumMemberNode(String name, String number) {
        this.name = name;
        this.number = number; // قد يكون null إذا لم تُكتب "= NUMBER"
    }

    public String getName()   { return name; }
    public String getNumber() { return number; }

    @Override
    public String toString() {
        if (number == null) return "Member: " + name;
        return "Member: " + name + " = " + number;
    }
}

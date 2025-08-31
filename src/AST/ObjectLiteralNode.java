package AST;

import java.util.ArrayList;
import java.util.List;

public class ObjectLiteralNode extends ExpressionNode {
    public static final class Field {
        public final String name;
        public final ExpressionNode value; // نستخدم ExpressionNode لتغطية value | array | object | call ...

        public Field(String name, ExpressionNode value) {
            this.name = name; this.value = value;
        }

        @Override
        public String toString() {
            return "Field\n    name: " + name + "\n    value: " + value;
        }
    }

    private final List<Field> fields = new ArrayList<>();
    public void addField(Field f) { fields.add(f); }
    public List<Field> getFields() { return fields; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ObjectLiteral");
        for (Field f : fields) sb.append("\n  ").append(f);
        return sb.toString();
    }
}

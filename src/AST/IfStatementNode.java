//package AST;
//
//
//
//import java.util.List;
//
//public class IfStatementNode extends StatementNode {
//    private final ExpressionNode condition;
//    private final StatementBlockNode ifBlock;
//    private final StatementBlockNode elseBlock;
//
//    public IfStatementNode(ExpressionNode condition, StatementBlockNode ifBlock, StatementBlockNode elseBlock) {
//        this.condition = condition;
//        this.ifBlock = ifBlock;
//        this.elseBlock = elseBlock;
//    }
//
//
//    public ExpressionNode getCondition() {
//        return condition;
//    }
//
//    public BlockNode getIfBlock() {
//        return ifBlock;
//    }
//
//    public BlockNode getElseBlock() {
//        return elseBlock;
//    }
//
//    @Override
//    public String toString() {
//        StringBuilder sb = new StringBuilder("IfStatement\n");
//
//        sb.append("  Condition:\n");
//        for (String line : condition.toString().split("\n")) {
//            sb.append("    ").append(line).append("\n");
//        }
//
//        sb.append("  IfBlock:\n");
//        for (String line : ifBlock.toString().split("\n")) {
//            sb.append("    ").append(line).append("\n");
//        }
//
//        if (elseBlock != null) {
//            sb.append("  ElseBlock:\n");
//            for (String line : elseBlock.toString().split("\n")) {
//                sb.append("    ").append(line).append("\n");
//            }
//        }
//
//        return sb.toString();
//    }
//}

package AST;

import java.util.ArrayList;
import java.util.List;

// ArrayExpressionNode
public class ArrayExpressionNode extends ExpressionNode {
    private java.util.List<ExpressionNode> elements;

    public ArrayExpressionNode(java.util.List<ExpressionNode> elements) {
        this.elements = elements;
    }

    @Override
    public String toString() {
        return "[" + elements + "]";
    }

    class ArrowFunctionExpressionNode extends ExpressionNode {
        private final List<ParameterNode> params = new ArrayList<>();
        private final BlockNode body;  // جسم الدالة (يمكن لاحقاً تعبير واحد إن أحببت)

        public ArrowFunctionExpressionNode(List<ParameterNode> params, BlockNode body) {
            if (params != null) this.params.addAll(params);
            this.body = body;
        }

        public List<ParameterNode> getParams() {
            return params;
        }

        public BlockNode getBody() {
            return body;
        }

        @Override
        public String toString() {
            StringBuilder ps = new StringBuilder();
            for (int i = 0; i < params.size(); i++) {
                if (i > 0) ps.append(", ");
                ps.append(params.get(i));
            }
            return "ArrowFunctionExpr\n  params: (" + ps + ")\n  body:\n" + body;
        }
    }
}

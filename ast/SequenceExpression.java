package ast;

import java.util.List;

public class SequenceExpression extends ASTNode {

    private final List<ASTNode> expressions;

    public SequenceExpression(List<ASTNode> expressions) {
        this.expressions = expressions;
    }

    @Override
    public String prettyPrint(String indent) {

        String result = indent + "SequenceExpression\n";

        result += indent + "  expressions:\n";

        for (int i = 0; i < expressions.size(); i++) {

            ASTNode expression = expressions.get(i);

            result += expression.prettyPrint(indent + "    ");
        }

        return result;
    }
}
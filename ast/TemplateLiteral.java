package ast;

import java.util.List;

public class TemplateLiteral extends ASTNode {

    private final List<ASTNode> quasis;
    private final List<ASTNode> expressions;

    public TemplateLiteral(List<ASTNode> quasis,
                           List<ASTNode> expressions) {
        this.quasis = quasis;
        this.expressions = expressions;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent + "TemplateLiteral\n");

        sb.append(indent + "  quasis:\n");

        for (ASTNode quasi : quasis) {
            sb.append(quasi.prettyPrint(indent + "    "));
        }

        sb.append(indent + "  expressions:\n");

        for (ASTNode expression : expressions) {
            sb.append(expression.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
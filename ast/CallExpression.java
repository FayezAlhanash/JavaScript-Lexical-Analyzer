package ast;

import java.util.List;

public class CallExpression extends ASTNode {

    private final ASTNode callee;
    private final List<ASTNode> arguments;
    private final boolean optional;

    public CallExpression(ASTNode callee,
                          List<ASTNode> arguments,
                          boolean optional) {
        this.callee = callee;
        this.arguments = arguments;
        this.optional = optional;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent + "CallExpression");
        sb.append(" [optional=" + optional + "]\n");

        sb.append(indent + "  callee:\n");
        sb.append(callee.prettyPrint(indent + "    "));

        sb.append(indent + "  arguments:\n");

        for (ASTNode arg : arguments) {
            sb.append(arg.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
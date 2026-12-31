package ast;

import java.util.List;

public class NewExpression extends ASTNode {

    private final ASTNode callee;
    private final List<ASTNode> arguments;

    public NewExpression(ASTNode callee,
                         List<ASTNode> arguments) {
        this.callee = callee;
        this.arguments = arguments;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent + "NewExpression\n");

        sb.append(indent + "  callee:\n");
        sb.append(callee.prettyPrint(indent + "    "));

        sb.append(indent + "  arguments:\n");

        for (ASTNode arg : arguments) {
            sb.append(arg.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
package ast;

public class AwaitExpression extends ASTNode {

    private final ASTNode argument;

    public AwaitExpression(ASTNode argument) {
        this.argument = argument;
    }

    @Override
    public String prettyPrint(String indent) {

        String result = indent + "AwaitExpression\n";

        result += indent + "  argument:\n";
        result += argument.prettyPrint(indent + "    ");

        return result;
    }
}
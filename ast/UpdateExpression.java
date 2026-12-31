package ast;

public class UpdateExpression extends ASTNode {

    private final String operator;
    private final ASTNode argument;
    private final boolean prefix;

    public UpdateExpression(String operator, ASTNode argument,
                            boolean prefix) {
        this.operator = operator;
        this.argument = argument;
        this.prefix = prefix;
    }

    @Override
    public String prettyPrint(String indent) {

        String result = indent + "UpdateExpression\n";

        result += indent + "  operator: " + operator + "\n";
        result += indent + "  prefix: " + prefix + "\n";

        result += indent + "  argument:\n";
        result += argument.prettyPrint(indent + "    ");

        return result;
    }
}
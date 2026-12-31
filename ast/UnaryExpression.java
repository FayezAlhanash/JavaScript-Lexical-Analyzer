package ast;

public class UnaryExpression extends ASTNode {

    private final String operator;
    private final ASTNode argument;
    private final boolean prefix;

    public UnaryExpression(String operator, ASTNode argument) {
        this.operator = operator;
        this.argument = argument;
        this.prefix = true;
    }

    @Override
    public String prettyPrint(String indent) {

        String result = indent + "UnaryExpression\n";

        result += indent + "  operator: " + operator + "\n";
        result += indent + "  prefix: " + prefix + "\n";

        result += indent + "  argument:\n";
        result += argument.prettyPrint(indent + "    ");

        return result;
    }
}
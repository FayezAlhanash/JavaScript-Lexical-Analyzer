package ast;

public class ReturnStatement extends ASTNode {
    private final ASTNode argument;

    public ReturnStatement(ASTNode argument) {
        this.argument = argument;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "ReturnStatement\n";
        if (argument != null) s += indent + "  argument:\n" + argument.prettyPrint(indent + "    ");
        return s;
    }
}
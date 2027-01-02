package ast;

public class ThrowStatement extends ASTNode {
    private final ASTNode argument;

    public ThrowStatement(ASTNode argument) {
        this.argument = argument;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "ThrowStatement\n"
                + indent + "  argument:\n" + argument.prettyPrint(indent + "    ");
    }
}
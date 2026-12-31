package ast;

public class SpreadElement extends ASTNode {

    private final ASTNode argument;

    public SpreadElement(ASTNode argument) {
        this.argument = argument;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "SpreadElement\n"
                + indent + "  argument:\n"
                + argument.prettyPrint(indent + "    ");
    }
}
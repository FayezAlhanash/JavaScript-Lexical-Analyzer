package ast;

public class Literal extends ASTNode {

    private final String value;

    public Literal(String value) {
        this.value = value;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "Literal: " + value + "\n";
    }
}
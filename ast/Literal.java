package ast;

public class Literal extends ASTNode {

    private final int value;

    public Literal(int value) {
        this.value = value;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "Literal: " + value + "\n";
    }
}
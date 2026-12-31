package ast;

public class Identifier extends ASTNode {

    private final String name;

    public Identifier(String name) {
        this.name = name;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "Identifier: " + name + "\n";
    }
}
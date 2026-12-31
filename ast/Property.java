package ast;

public class Property extends ASTNode {

    private final ASTNode key;
    private final ASTNode value;
    private final boolean computed;
    private final boolean shorthand;

    public Property(ASTNode key,
                    ASTNode value,
                    boolean computed,
                    boolean shorthand) {
        this.key = key;
        this.value = value;
        this.computed = computed;
        this.shorthand = shorthand;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "Property"
                + " [computed=" + computed
                + ", shorthand=" + shorthand + "]\n"
                + indent + "  key:\n"
                + key.prettyPrint(indent + "    ")
                + indent + "  value:\n"
                + value.prettyPrint(indent + "    ");
    }
}
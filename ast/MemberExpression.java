package ast;

public class MemberExpression extends ASTNode {

    private final ASTNode object;
    private final ASTNode property;
    private final boolean computed;
    private final boolean optional;

    public MemberExpression(ASTNode object,
                            ASTNode property,
                            boolean computed,
                            boolean optional) {
        this.object = object;
        this.property = property;
        this.computed = computed;
        this.optional = optional;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "MemberExpression"
                + " [computed=" + computed
                + ", optional=" + optional + "]\n"
                + indent + "  object:\n"
                + object.prettyPrint(indent + "    ")
                + indent + "  property:\n"
                + property.prettyPrint(indent + "    ");
    }
}
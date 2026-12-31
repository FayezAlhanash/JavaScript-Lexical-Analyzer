package ast;

public class ChainExpression extends ASTNode {

    private final ASTNode expression;

    public ChainExpression(ASTNode expression) {
        this.expression = expression;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "ChainExpression\n"
                + indent + "  expression:\n"
                + expression.prettyPrint(indent + "    ");
    }
}
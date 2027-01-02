package ast;

public class ExpressionStatement extends ASTNode {
    private final ASTNode expression;

    public ExpressionStatement(ASTNode expression) {
        this.expression = expression;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "ExpressionStatement\n"
                + indent + "  expression:\n" + expression.prettyPrint(indent + "    ");
    }
}
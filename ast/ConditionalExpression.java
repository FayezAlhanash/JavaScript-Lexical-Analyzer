package ast;

public class ConditionalExpression extends ASTNode {

    private final ASTNode test;
    private final ASTNode consequent;
    private final ASTNode alternate;

    public ConditionalExpression(ASTNode test,
                                 ASTNode consequent,
                                 ASTNode alternate) {
        this.test = test;
        this.consequent = consequent;
        this.alternate = alternate;
    }

    @Override
    public String prettyPrint(String indent) {

        String result = indent + "ConditionalExpression\n";

        result += indent + "  test:\n";
        result += test.prettyPrint(indent + "    ");

        result += indent + "  consequent:\n";
        result += consequent.prettyPrint(indent + "    ");

        result += indent + "  alternate:\n";
        result += alternate.prettyPrint(indent + "    ");

        return result;
    }
}
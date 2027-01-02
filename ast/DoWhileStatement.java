package ast;

public class DoWhileStatement extends ASTNode {
    private final ASTNode body, test;

    public DoWhileStatement(ASTNode body, ASTNode test) {
        this.body = body;
        this.test = test;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "DoWhileStatement\n"
                + indent + "  body:\n" + body.prettyPrint(indent + "    ")
                + indent + "  test:\n" + test.prettyPrint(indent + "    ");
    }
}
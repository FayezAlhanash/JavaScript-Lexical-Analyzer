package ast;

public class WhileStatement extends ASTNode {
    private final ASTNode test, body;

    public WhileStatement(ASTNode test, ASTNode body) {
        this.test = test;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "WhileStatement\n"
                + indent + "  test:\n" + test.prettyPrint(indent + "    ")
                + indent + "  body:\n" + body.prettyPrint(indent + "    ");
    }
}
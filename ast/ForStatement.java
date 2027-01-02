package ast;

public class ForStatement extends ASTNode {
    private final ASTNode init, test, update, body;

    public ForStatement(ASTNode init, ASTNode test, ASTNode update, ASTNode body) {
        this.init = init;
        this.test = test;
        this.update = update;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "ForStatement\n";
        if (init != null) s += indent + "  init:\n" + init.prettyPrint(indent + "    ");
        if (test != null) s += indent + "  test:\n" + test.prettyPrint(indent + "    ");
        if (update != null) s += indent + "  update:\n" + update.prettyPrint(indent + "    ");
        return s + indent + "  body:\n" + body.prettyPrint(indent + "    ");
    }
}
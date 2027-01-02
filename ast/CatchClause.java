package ast;

public class CatchClause extends ASTNode {
    private final ASTNode param, body;

    public CatchClause(ASTNode param, ASTNode body) {
        this.param = param;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "CatchClause\n";
        if (param != null) s += indent + "  param:\n" + param.prettyPrint(indent + "    ");
        return s + indent + "  body:\n" + body.prettyPrint(indent + "    ");
    }
}
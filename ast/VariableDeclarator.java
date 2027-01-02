package ast;

public class VariableDeclarator extends ASTNode {
    private final ASTNode id, init;

    public VariableDeclarator(ASTNode id, ASTNode init) {
        this.id = id;
        this.init = init;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "VariableDeclarator\n"
                + indent + "  id:\n" + id.prettyPrint(indent + "    ");
        if (init != null) s += indent + "  init:\n" + init.prettyPrint(indent + "    ");
        return s;
    }
}
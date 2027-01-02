package ast;

public class IfStatement extends ASTNode {
    private final ASTNode test, consequent, alternate;

    public IfStatement(ASTNode test, ASTNode consequent, ASTNode alternate) {
        this.test = test;
        this.consequent = consequent;
        this.alternate = alternate;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "IfStatement\n"
                + indent + "  test:\n" + test.prettyPrint(indent + "    ")
                + indent + "  consequent:\n" + consequent.prettyPrint(indent + "    ");
        if (alternate != null) {
            s += indent + "  alternate:\n" + alternate.prettyPrint(indent + "    ");
        }
        return s;
    }
}
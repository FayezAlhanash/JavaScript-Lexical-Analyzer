package ast;

public class BreakStatement extends ASTNode {

    @Override
    public String prettyPrint(String indent) {
        return indent + "BreakStatement\n";
    }
}
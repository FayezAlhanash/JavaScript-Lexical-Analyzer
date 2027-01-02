package ast;

public class ContinueStatement extends ASTNode {

    @Override
    public String prettyPrint(String indent) {
        return indent + "ContinueStatement\n";
    }
}
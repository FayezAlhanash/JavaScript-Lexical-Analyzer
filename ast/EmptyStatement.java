package ast;

public class EmptyStatement extends ASTNode {

    @Override
    public String prettyPrint(String indent) {
        return indent + "EmptyStatement\n";
    }
}
package ast;

public class ThisExpression extends ASTNode {

    @Override
    public String prettyPrint(String indent) {

        return indent + "ThisExpression\n";
    }
}
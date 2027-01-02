package ast;

import java.util.List;

public class BlockStatement extends ASTNode {
    private final List<ASTNode> body;

    public BlockStatement(List<ASTNode> body) {
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "BlockStatement\n" + indent + "  body:\n";
        for (ASTNode n : body) s += n.prettyPrint(indent + "    ");
        return s;
    }
}
package ast;

import java.util.List;

public class SwitchCase extends ASTNode {
    private final ASTNode test;
    private final List<ASTNode> consequent;

    public SwitchCase(ASTNode test, List<ASTNode> consequent) {
        this.test = test;
        this.consequent = consequent;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "SwitchCase\n";
        s += test == null ? indent + "  test: null\n"
                : indent + "  test:\n" + test.prettyPrint(indent + "    ");
        s += indent + "  consequent:\n";
        for (ASTNode n : consequent) s += n.prettyPrint(indent + "    ");
        return s;
    }
}
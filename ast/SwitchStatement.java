package ast;

import java.util.List;

public class SwitchStatement extends ASTNode {
    private final ASTNode discriminant;
    private final List<ASTNode> cases;

    public SwitchStatement(ASTNode discriminant, List<ASTNode> cases) {
        this.discriminant = discriminant;
        this.cases = cases;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "SwitchStatement\n"
                + indent + "  discriminant:\n" + discriminant.prettyPrint(indent + "    ")
                + indent + "  cases:\n";
        for (ASTNode c : cases) s += c.prettyPrint(indent + "    ");
        return s;
    }
}
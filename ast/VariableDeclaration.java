package ast;

import java.util.List;

public class VariableDeclaration extends ASTNode {
    private final String kind;
    private final List<ASTNode> declarations;

    public VariableDeclaration(String kind, List<ASTNode> declarations) {
        this.kind = kind;
        this.declarations = declarations;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "VariableDeclaration [" + kind + "]\n"
                + indent + "  declarations:\n";
        for (ASTNode d : declarations) s += d.prettyPrint(indent + "    ");
        return s;
    }
}
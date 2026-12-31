package ast;

import java.util.List;

public class ObjectExpression extends ASTNode {

    private final List<ASTNode> properties;

    public ObjectExpression(List<ASTNode> properties) {
        this.properties = properties;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent + "ObjectExpression\n");
        sb.append(indent + "  properties:\n");

        for (ASTNode property : properties) {
            sb.append(property.prettyPrint(indent + "    "));
        }

        return sb.toString();
    }
}
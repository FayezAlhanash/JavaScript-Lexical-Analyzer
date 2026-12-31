package ast;

import java.util.List;

public class ArrayExpression extends ASTNode {

    private final List<ASTNode> elements;

    public ArrayExpression(List<ASTNode> elements) {
        this.elements = elements;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder();

        sb.append(indent + "ArrayExpression\n");
        sb.append(indent + "  elements:\n");

        for (ASTNode element : elements) {
            if (element == null) {
                sb.append(indent + "    null\n");
            } else {
                sb.append(element.prettyPrint(indent + "    "));
            }
        }

        return sb.toString();
    }
}
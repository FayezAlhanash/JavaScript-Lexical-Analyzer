package ast;

public class AssignmentExpression extends ASTNode {

    private final String operator;
    private final ASTNode left;
    private final ASTNode right;

    public AssignmentExpression(String operator, ASTNode left,
                                ASTNode right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    @Override
    public String prettyPrint(String indent) {

        String result = indent + "AssignmentExpression\n";

        result += indent + "  operator: " + operator + "\n";

        result += indent + "  left:\n";
        result += left.prettyPrint(indent + "    ");

        result += indent + "  right:\n";
        result += right.prettyPrint(indent + "    ");

        return result;
    }
}
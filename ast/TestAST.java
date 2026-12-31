package ast;

public class TestAST {

    public static void main(String[] args) {

        Identifier x = new Identifier("x");

        ThisExpression thisExpr = new ThisExpression();

        AssignmentExpression assign =
                new AssignmentExpression("=", x, thisExpr);

        System.out.print(assign.prettyPrint(""));
    }
}
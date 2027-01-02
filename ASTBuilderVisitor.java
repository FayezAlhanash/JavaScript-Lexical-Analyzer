import ast.ASTNode;
import ast.BinaryExpression;
import ast.LogicalExpression;
import ast.UnaryExpression;
import ast.UpdateExpression;
import ast.AssignmentExpression;
import ast.ConditionalExpression;
import ast.SequenceExpression;
import ast.ThisExpression;
import ast.Identifier;
import ast.Literal;
import ast.AwaitExpression;

import java.util.ArrayList;
import java.util.List;

public class ASTBuilderVisitor
        extends JavaScriptParserBaseVisitor<ASTNode> {



    @Override
    public ASTNode visitAddSubExpr(
            JavaScriptParser.AddSubExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new BinaryExpression(operator, left, right);
    }

    @Override
    public ASTNode visitMulDivModExpr(
            JavaScriptParser.MulDivModExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new BinaryExpression(operator, left, right);
    }


    @Override
    public ASTNode visitShiftExpr(
            JavaScriptParser.ShiftExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new BinaryExpression(operator, left, right);
    }


    @Override
    public ASTNode visitRelationalExpr(
            JavaScriptParser.RelationalExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new BinaryExpression(operator, left, right);
    }


    @Override
    public ASTNode visitEqualityExpr(
            JavaScriptParser.EqualityExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new BinaryExpression(operator, left, right);
    }


    @Override
    public ASTNode visitBitwiseAndExpr(
            JavaScriptParser.BitwiseAndExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new BinaryExpression(operator, left, right);
    }

    @Override
    public ASTNode visitBitwiseXorExpr(
            JavaScriptParser.BitwiseXorExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new BinaryExpression(operator, left, right);
    }

    @Override
    public ASTNode visitBitwiseOrExpr(
            JavaScriptParser.BitwiseOrExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new BinaryExpression(operator, left, right);
    }


    @Override
    public ASTNode visitLogicalAndExpr(
            JavaScriptParser.LogicalAndExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new LogicalExpression(operator, left, right);
    }

    @Override
    public ASTNode visitLogicalOrExpr(
            JavaScriptParser.LogicalOrExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new LogicalExpression(operator, left, right);
    }


    @Override
    public ASTNode visitAssignmentExpr(
            JavaScriptParser.AssignmentExprContext ctx) {

        ASTNode left = visit(ctx.expression(0));
        ASTNode right = visit(ctx.expression(1));

        String operator = ctx.getChild(1).getText();

        return new AssignmentExpression(operator, left, right);
    }


    @Override
    public ASTNode visitTernaryExpr(
            JavaScriptParser.TernaryExprContext ctx) {

        ASTNode test = visit(ctx.expression(0));

        ASTNode consequent = visit(ctx.expression(1));

        ASTNode alternate = visit(ctx.ternaryFalse());

        return new ConditionalExpression(
                test, consequent, alternate
        );
    }

    @Override
    public ASTNode visitTernaryFalse(
            JavaScriptParser.TernaryFalseContext ctx) {

        return visit(ctx.expression());
    }


    @Override
    public ASTNode visitThisExpr(
            JavaScriptParser.ThisExprContext ctx) {

        return new ThisExpression();
    }


    @Override
    public ASTNode visitExpressionList(
            JavaScriptParser.ExpressionListContext ctx) {

        if (ctx.expression().size() == 1) {
            return visit(ctx.expression(0));
        }

        List<ASTNode> expressions = new ArrayList<>();

        for (int i = 0; i < ctx.expression().size(); i++) {

            ASTNode expression = visit(ctx.expression(i));

            expressions.add(expression);
        }

        return new SequenceExpression(expressions);
    }


    @Override
    public ASTNode visitParenthesizedExpr(
            JavaScriptParser.ParenthesizedExprContext ctx) {

        return visit(ctx.expressionList());
    }


    @Override
    public ASTNode visitPostfixExpr(
            JavaScriptParser.PostfixExprContext ctx) {

        ASTNode argument = visit(ctx.expression());

        String operator = ctx.getChild(1).getText();

        return new UpdateExpression(operator, argument, false);
    }


    @Override
    public ASTNode visitUnaryExpr(
            JavaScriptParser.UnaryExprContext ctx) {

        String operator = ctx.getChild(0).getText();

        ASTNode argument = visit(ctx.unaryNoPower());

        if (operator.equals("++") || operator.equals("--")) {

            return new UpdateExpression(
                    operator, argument, true
            );
        }

        return new UnaryExpression(operator, argument);
    }


    @Override
    public ASTNode visitUnaryNoPower(
            JavaScriptParser.UnaryNoPowerContext ctx) {

        ASTNode result = visit(ctx.powerAtom());

        for (int i = ctx.unaryOperator().size() - 1; i >= 0; i--) {

            String operator = ctx.unaryOperator(i).getText();

            if (operator.equals("await")) {

                result = new AwaitExpression(result);

            } else {

                result = new UnaryExpression(operator, result);
            }
        }

        return result;
    }


    @Override
    public ASTNode visitPowerExpr(
            JavaScriptParser.PowerExprContext ctx) {

        ASTNode left = visit(ctx.powerAtom());

        ASTNode right = visit(ctx.powerRight());

        return new BinaryExpression("**", left, right);
    }


    @Override
    public ASTNode visitPowerRight(
            JavaScriptParser.PowerRightContext ctx) {

        ASTNode result = visit(ctx.powerAtom());

        if (ctx.powerRight() != null) {

            ASTNode right = visit(ctx.powerRight());

            return new BinaryExpression("**", result, right);
        }

        for (int i = ctx.unaryOperator().size() - 1; i >= 0; i--) {

            String operator = ctx.unaryOperator(i).getText();

            if (operator.equals("await")) {

                result = new AwaitExpression(result);

            } else {

                result = new UnaryExpression(operator, result);
            }
        }

        return result;
    }


    @Override
    public ASTNode visitPowerAtom(
            JavaScriptParser.PowerAtomContext ctx) {

        ASTNode result;

        if (ctx.literal() != null) {

            result = visit(ctx.literal());

        } else if (ctx.identifier() != null) {

            result = visit(ctx.identifier());

        } else if (ctx.THIS() != null) {

            result = new ThisExpression();

        } else if (ctx.expressionList() != null) {

            result = visit(ctx.expressionList());

        } else if (ctx.arrayLiteral() != null) {

            result = visit(ctx.arrayLiteral());

        } else if (ctx.objectLiteral() != null) {

            result = visit(ctx.objectLiteral());

        } else if (ctx.functionExpression() != null) {

            result = visit(ctx.functionExpression());

        } else {

            result = visit(ctx.arrowFunction());
        }

        int first = 0;

        while (first < ctx.getChildCount()) {

            String operator = ctx.getChild(first).getText();

            if (operator.equals("++") || operator.equals("--")) {

                first++;

            } else {

                break;
            }
        }

        int last = ctx.getChildCount() - 1;

        String lastOperator = ctx.getChild(last).getText();

        if (lastOperator.equals("++") ||
                lastOperator.equals("--")) {

            result = new UpdateExpression(
                    lastOperator, result, false
            );

            last--;
        }

        int baseEnd = first;

        if (ctx.expressionList() != null) {

            baseEnd = first + 2;
        }


        if (last > baseEnd) {

            throw new UnsupportedOperationException(
                    "Member and call expressions are not integrated yet"
            );
        }

        for (int i = first - 1; i >= 0; i--) {

            String operator = ctx.getChild(i).getText();

            result = new UpdateExpression(
                    operator, result, true
            );
        }

        return result;
    }


    @Override
    public ASTNode visitLiteralExpr(
            JavaScriptParser.LiteralExprContext ctx) {

        return visit(ctx.literal());
    }

    @Override
    public ASTNode visitIdentifierExpr(
            JavaScriptParser.IdentifierExprContext ctx) {

        return visit(ctx.identifier());
    }

    @Override
    public ASTNode visitLiteral(
            JavaScriptParser.LiteralContext ctx) {

        if (ctx.templateLiteral() != null) {
            return visit(ctx.templateLiteral());
        }

        return new Literal(ctx.getText());
    }

    @Override
    public ASTNode visitIdentifier(
            JavaScriptParser.IdentifierContext ctx) {

        return new Identifier(ctx.getText());
    }

    @Override
    public ASTNode visitAwaitExpr(
            JavaScriptParser.AwaitExprContext ctx) {

        ASTNode argument = visit(ctx.unaryNoPower());

        return new AwaitExpression(argument);
    }
}
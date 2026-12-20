import org.antlr.v4.runtime.Token;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class AsyncChecker extends JavaScriptParserBaseListener {


    private final Deque<boolean[]> contexts = new ArrayDeque<>();
    private final List<String> errors = new ArrayList<>();

    @Override
    public void enterFunctionDeclaration(JavaScriptParser.FunctionDeclarationContext ctx) {
        contexts.push(new boolean[] { ctx.ASYNC() != null, ctx.MULTIPLY() != null, false });
    }

    @Override
    public void exitFunctionDeclaration(JavaScriptParser.FunctionDeclarationContext ctx) {
        contexts.pop();
    }

    @Override
    public void enterFunctionExpression(JavaScriptParser.FunctionExpressionContext ctx) {
        contexts.push(new boolean[] { ctx.ASYNC() != null, ctx.MULTIPLY() != null, false });
    }

    @Override
    public void exitFunctionExpression(JavaScriptParser.FunctionExpressionContext ctx) {
        contexts.pop();
    }

    @Override
    public void enterArrowFunction(JavaScriptParser.ArrowFunctionContext ctx) {
        contexts.push(new boolean[] { ctx.ASYNC() != null, false, false });
    }

    @Override
    public void exitArrowFunction(JavaScriptParser.ArrowFunctionContext ctx) {
        contexts.pop();
    }


    @Override
    public void enterFormalParameterList(JavaScriptParser.FormalParameterListContext ctx) {
        if (!contexts.isEmpty()) contexts.peek()[2] = true;
    }

    @Override
    public void exitFormalParameterList(JavaScriptParser.FormalParameterListContext ctx) {
        if (!contexts.isEmpty()) contexts.peek()[2] = false;
    }

    @Override
    public void enterAwaitExpr(JavaScriptParser.AwaitExprContext ctx) {
        checkAwait(ctx.getStart());
    }

    @Override
    public void enterUnaryOperator(JavaScriptParser.UnaryOperatorContext ctx) {
        if (ctx.AWAIT() != null) {
            checkAwait(ctx.getStart());
        }
    }

    private void checkAwait(Token t) {
        if (!contexts.isEmpty() && contexts.peek()[2]) {
            report(t, "'await' is not allowed in function parameters (including default values)");
        } else if (contexts.isEmpty() || !contexts.peek()[0]) {
            report(t, "'await' is only valid inside an async function");
        }
    }

    @Override
    public void enterYieldExpression(JavaScriptParser.YieldExpressionContext ctx) {
        if (!contexts.isEmpty() && contexts.peek()[2]) {
            report(ctx.getStart(), "'yield' is not allowed in function parameters (including default values)");
        } else if (contexts.isEmpty() || !contexts.peek()[1]) {
            report(ctx.getStart(), "'yield' is only valid inside a generator function (function*)");
        }
    }

    private void report(Token t, String msg) {
        errors.add("Semantic Error at Line: " + t.getLine()
                + ", Column: " + (t.getCharPositionInLine() + 1)
                + " | " + msg);
    }

    public List<String> getErrors() {
        return errors;
    }
}



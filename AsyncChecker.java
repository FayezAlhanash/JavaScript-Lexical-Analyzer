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
        contexts.push(new boolean[] { ctx.ASYNC() != null, ctx.MULTIPLY() != null });
    }

    @Override
    public void exitFunctionDeclaration(JavaScriptParser.FunctionDeclarationContext ctx) {
        contexts.pop();
    }

    @Override
    public void enterAwaitExpr(JavaScriptParser.AwaitExprContext ctx) {
        if (contexts.isEmpty() || !contexts.peek()[0]) {
            report(ctx.getStart(), "'await' is only valid inside an async function");
        }
    }

    @Override
    public void enterYieldStatement(JavaScriptParser.YieldStatementContext ctx) {
        if (contexts.isEmpty() || !contexts.peek()[1]) {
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
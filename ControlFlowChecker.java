import org.antlr.v4.runtime.Token;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class ControlFlowChecker extends JavaScriptParserBaseListener {

    private static class Frame {
        final boolean inFunction;
        int loops = 0;
        int switches = 0;

        Frame(boolean inFunction) {
            this.inFunction = inFunction;
        }
    }

    private final Deque<Frame> frames = new ArrayDeque<>();
    private final List<String> errors = new ArrayList<>();

    public ControlFlowChecker() {
        frames.push(new Frame(false)); // المستوى العام للبرنامج
    }

    // ---------- التوابع: سياق جديد ----------
    @Override
    public void enterFunctionDeclaration(JavaScriptParser.FunctionDeclarationContext ctx) {
        frames.push(new Frame(true));
    }

    @Override
    public void exitFunctionDeclaration(JavaScriptParser.FunctionDeclarationContext ctx) {
        frames.pop();
    }

    @Override
    public void enterFunctionExpression(JavaScriptParser.FunctionExpressionContext ctx) {
        frames.push(new Frame(true));
    }

    @Override
    public void exitFunctionExpression(JavaScriptParser.FunctionExpressionContext ctx) {
        frames.pop();
    }

    @Override
    public void enterArrowFunction(JavaScriptParser.ArrowFunctionContext ctx) {
        frames.push(new Frame(true));
    }

    @Override
    public void exitArrowFunction(JavaScriptParser.ArrowFunctionContext ctx) {
        frames.pop();
    }

    // ---------- الحلقات و switch ----------
    @Override
    public void enterWhileStatement(JavaScriptParser.WhileStatementContext ctx) {
        frames.peek().loops++;
    }

    @Override
    public void exitWhileStatement(JavaScriptParser.WhileStatementContext ctx) {
        frames.peek().loops--;
    }

    @Override
    public void enterDoWhileStatement(JavaScriptParser.DoWhileStatementContext ctx) {
        frames.peek().loops++;
    }

    @Override
    public void exitDoWhileStatement(JavaScriptParser.DoWhileStatementContext ctx) {
        frames.peek().loops--;
    }

    @Override
    public void enterForStatement(JavaScriptParser.ForStatementContext ctx) {
        frames.peek().loops++;
    }

    @Override
    public void exitForStatement(JavaScriptParser.ForStatementContext ctx) {
        frames.peek().loops--;
    }

    @Override
    public void enterSwitchStatement(JavaScriptParser.SwitchStatementContext ctx) {
        frames.peek().switches++;
    }

    @Override
    public void exitSwitchStatement(JavaScriptParser.SwitchStatementContext ctx) {
        frames.peek().switches--;
    }

    // ---------- التحقق ----------
    @Override
    public void enterBreakStatement(JavaScriptParser.BreakStatementContext ctx) {
        Frame f = frames.peek();
        if (f.loops == 0 && f.switches == 0) {
            report(ctx.getStart(), "'break' is only valid inside a loop or a switch statement");
        }
    }

    @Override
    public void enterContinueStatement(JavaScriptParser.ContinueStatementContext ctx) {
        if (frames.peek().loops == 0) {
            report(ctx.getStart(), "'continue' is only valid inside a loop");
        }
    }

    @Override
    public void enterReturnStatement(JavaScriptParser.ReturnStatementContext ctx) {
        if (!frames.peek().inFunction) {
            report(ctx.getStart(), "'return' is only valid inside a function");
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
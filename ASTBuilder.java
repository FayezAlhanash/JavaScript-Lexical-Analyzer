import ast.*;
import java.util.List;
import java.util.ArrayList;

public class ASTBuilder
        extends JavaScriptParserBaseVisitor<ASTNode> {

    @Override
    public ASTNode visitMemberArrayCallExpr(
            JavaScriptParser.MemberArrayCallExprContext ctx) {

        ASTNode object = visit(ctx.expression(0));

        // 1. Dot member access
        if (ctx.DOT() != null) {

            ASTNode property = visit(ctx.identifierName());

            return finishChain(ctx,
                    new MemberExpression(
                            object,
                            property,
                            false,
                            false
                    )
            );
        }

        // 2. Computed member access
        if (ctx.LBRACKET() != null
                && ctx.OPTIONAL_CHAINING() == null) {

            ASTNode property = visit(ctx.expression(1));

            return finishChain(ctx,
                    new MemberExpression(
                            object,
                            property,
                            true,
                            false
                    )
            );
        }

        // 3. Function call
        if (ctx.LPAREN() != null
                && ctx.OPTIONAL_CHAINING() == null) {

            return finishChain(ctx,
                    new CallExpression(
                            object,
                            buildArguments(ctx.argumentList()),
                            false
                    )
            );
        }

        // 4. Optional dot member access
        if (ctx.OPTIONAL_CHAINING() != null
                && ctx.identifierName() != null) {

            ASTNode property = visit(ctx.identifierName());

            return finishChain(ctx,
                    new MemberExpression(
                            object,
                            property,
                            false,
                            true
                    )
            );
        }

        // 5. Optional computed member access
        if (ctx.OPTIONAL_CHAINING() != null
                && ctx.LBRACKET() != null) {

            ASTNode property = visit(ctx.expression(1));

            return finishChain(ctx,
                    new MemberExpression(
                            object,
                            property,
                            true,
                            true
                    )
            );
        }

        // 6. Optional function call
        if (ctx.OPTIONAL_CHAINING() != null
                && ctx.LPAREN() != null) {

            return finishChain(ctx,
                    new CallExpression(
                            object,
                            buildArguments(ctx.argumentList()),
                            true
                    )
            );
        }

        return null;
    }

    @Override
    public ASTNode visitArgument(
            JavaScriptParser.ArgumentContext ctx) {

        ASTNode argument = visit(ctx.expression());

        if (ctx.SPREAD() != null) {
            return new SpreadElement(argument);
        }

        return argument;
    }

    // Build function arguments
    private List<ASTNode> buildArguments(
            JavaScriptParser.ArgumentListContext ctx) {

        List<ASTNode> arguments = new ArrayList<>();

        if (ctx != null) {

            for (JavaScriptParser.ArgumentContext arg
                    : ctx.argument()) {

                arguments.add(visit(arg));
            }
        }

        return arguments;
    }

    // Detect optional chaining
    private boolean hasOptionalChain(
            JavaScriptParser.ExpressionContext ctx) {

        if (ctx instanceof
                JavaScriptParser.MemberArrayCallExprContext) {

            JavaScriptParser.MemberArrayCallExprContext member =
                    (JavaScriptParser.MemberArrayCallExprContext) ctx;

            if (member.OPTIONAL_CHAINING() != null) {
                return true;
            }

            return hasOptionalChain(member.expression(0));
        }

        return false;
    }

    // Wrap the complete optional chain
    private ASTNode finishChain(
            JavaScriptParser.MemberArrayCallExprContext ctx,
            ASTNode node) {

        if (ctx.getParent() instanceof
                JavaScriptParser.MemberArrayCallExprContext) {

            JavaScriptParser.MemberArrayCallExprContext parent =
                    (JavaScriptParser.MemberArrayCallExprContext)
                            ctx.getParent();

            if (parent.expression(0) == ctx) {
                return node;
            }
        }

        if (hasOptionalChain(ctx)) {
            return new ChainExpression(node);
        }

        return node;
    }


    @Override
    public ASTNode visitArrayElement(
            JavaScriptParser.ArrayElementContext ctx) {

        ASTNode element = visit(ctx.expression());

        if (ctx.SPREAD() != null) {
            return new SpreadElement(element);
        }

        return element;
    }
    @Override
    public ASTNode visitArrayLiteral(
            JavaScriptParser.ArrayLiteralContext ctx) {

        List<ASTNode> elements = new ArrayList<>();

        for (var child : ctx.children) {

            if (child instanceof
                    JavaScriptParser.ArrayElementContext) {

                elements.add(visit(child));
            }

            else if (child instanceof
                    JavaScriptParser.ElisionContext) {

                JavaScriptParser.ElisionContext elision =
                        (JavaScriptParser.ElisionContext) child;

                for (int i = 0; i < elision.COMMA().size(); i++) {
                    elements.add(null);
                }
            }
        }

        return new ArrayExpression(elements);
    }

    @Override
    public ASTNode visitPropertyDefinition(
            JavaScriptParser.PropertyDefinitionContext ctx) {

        // Spread property
        if (ctx.SPREAD() != null) {
            return new SpreadElement(visit(ctx.expression()));
        }

        // Regular or computed property
        if (ctx.propertyName() != null) {

            ASTNode key = visit(ctx.propertyName());
            ASTNode value = visit(ctx.expression());

            boolean computed =
                    ctx.propertyName().LBRACKET() != null;

            return new Property(
                    key, value, computed, false
            );
        }

        // Shorthand property
        ASTNode key = visit(ctx.identifier());
        ASTNode value = visit(ctx.identifier());

        return new Property(
                key, value, false, true
        );
    }
    @Override
    public ASTNode visitPropertyName(
            JavaScriptParser.PropertyNameContext ctx) {

        if (ctx.expression() != null) {
            return visit(ctx.expression());
        }

        if (ctx.identifierName() != null) {
            return visit(ctx.identifierName());
        }

        if (ctx.numericLiteral() != null) {
            return visit(ctx.numericLiteral());
        }

        // String property name
        return visit(ctx.STRING());
    }
    @Override
    public ASTNode visitObjectLiteral(
            JavaScriptParser.ObjectLiteralContext ctx) {

        List<ASTNode> properties = new ArrayList<>();

        for (JavaScriptParser.PropertyDefinitionContext property
                : ctx.propertyDefinition()) {

            properties.add(visit(property));
        }

        return new ObjectExpression(properties);
    }
    @Override
    public ASTNode visitNewExpression(
            JavaScriptParser.NewExpressionContext ctx) {

        ASTNode callee = visit(ctx.newTarget());

        List<ASTNode> arguments =
                buildArguments(ctx.argumentList());

        return new NewExpression(callee, arguments);
    }
    @Override
    public ASTNode visitNewTarget(
            JavaScriptParser.NewTargetContext ctx) {

        ASTNode target = null;

        for (var child : ctx.children) {

            if (child instanceof JavaScriptParser.IdentifierContext) {
                target = visit(child);

            } else if (child instanceof JavaScriptParser.IdentifierNameContext) {
                target = new MemberExpression(
                        target, visit(child), false, false);

            } else if (child instanceof JavaScriptParser.ExpressionContext) {

                if (target == null) {
                    target = visit(child);
                } else {
                    target = new MemberExpression(
                            target, visit(child), true, false);
                }
            }
        }

        return target;
    }
    @Override
    public ASTNode visitTemplateLiteral(
            JavaScriptParser.TemplateLiteralContext ctx) {

        List<ASTNode> quasis = new ArrayList<>();
        List<ASTNode> expressions = new ArrayList<>();

        for (int i = 0; i < ctx.TEMPLATE().size(); i++) {

            String raw = ctx.TEMPLATE(i).getText();

            boolean tail = i == ctx.TEMPLATE().size() - 1;

            if (i == 0) {
                raw = raw.substring(1);
            }

            if (tail) {
                raw = raw.substring(0, raw.length() - 1);
            } else {
                raw = raw.substring(0, raw.length() - 2);
            }

            quasis.add(new TemplateElement(
                    raw, cookTemplate(raw), tail));
        }

        for (var expr : ctx.expression()) {
            expressions.add(visit(expr));
        }

        return new TemplateLiteral(quasis, expressions);
    }
    private String cookTemplate(String raw) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);

            if (c == '\\' && i + 1 < raw.length()) {
                char next = raw.charAt(++i);

                switch (next) {
                    case 'n': result.append('\n'); break;
                    case 't': result.append('\t'); break;
                    case 'r': result.append('\r'); break;
                    case 'b': result.append('\b'); break;
                    case 'f': result.append('\f'); break;
                    case 'v': result.append('\u000B'); break;
                    default: result.append(next);
                }
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
    @Override
    public ASTNode visitExpressionStatement(
            JavaScriptParser.ExpressionStatementContext ctx) {

        return visit(ctx.expression());
    }
    @Override
    public ASTNode visitParenthesizedExpr(
            JavaScriptParser.ParenthesizedExprContext ctx) {

        return visit(ctx.expressionList().expression(0));
    }
}
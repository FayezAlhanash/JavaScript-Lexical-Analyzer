import ast.ASTNode;
import org.antlr.v4.runtime.*;

public class TestVisitor {

    public static void main(String[] args) {

        String[] tests = {

                // Arithmetic
                "5 + 3 * 2",
                "10 - 4",
                "20 / 5",
                "10 % 3",
                "(5 + 3) * 2",
                "10 - 5 - 2",

                // Power
                "2 ** 3",
                "2 ** 3 ** 2",
                "2 ** -3",
                "(-2) ** 2",
                "2 ** 3 ** -2",

                // Relational
                "5 > 3",
                "5 < 10",
                "x >= 4",
                "x <= 8",
                "x in y",
                "x instanceof y",

                // Equality
                "5 == 5",
                "5 != 3",
                "x === y",
                "x !== y",

                // Logical
                "x && y",
                "x || y",
                "x ?? y",
                "5 > 3 && 8 < 10 || 4 == 2",

                // Bitwise
                "5 & 3",
                "5 | 3",
                "5 ^ 3",
                "5 << 2",
                "8 >> 1",
                "8 >>> 1",

                // Unary
                "-5",
                "+x",
                "!x",
                "~x",
                "typeof x",
                "!!x",
                "!-5",
                "-(5 + 3)",

                // Update
                "++x",
                "--x",
                "x++",
                "x--",

                // Assignment
                "x = 5",
                "x += 4 * 2",
                "x -= 3",
                "x *= 2",
                "x /= 5",
                "x %= 2",
                "x **= 3",
                "x &&= y",
                "x ||= y",
                "x ??= y",
                "x = y = 5",

                // Conditional
                "x > 5 ? 10 : 20",
                "x > 5 ? 10 + 2 : 20 * 3",
                "x ? y : z ? 1 : 2",

                // Sequence
                "(x = 5, y = 10, x + y)",
                "(a, b, c)",

                // This
                "this",
                "x = this",

                // Combined
                "x = (5 + 3) * 2",
                "x = 2 ** 3 ** 2",
                "x = 5 > 3 ? 10 : 20",
                "!(5 > 3 && 8 < 10)"
        };

        int passed = 0;
        int failed = 0;

        for (int i = 0; i < tests.length; i++) {

            String input = tests[i];

            System.out.println("----------------------------");
            System.out.println("Test " + (i + 1));
            System.out.println("Input: " + input);

            try {

                JavaScriptLexer lexer = new JavaScriptLexer(
                        CharStreams.fromString(input)
                );

                CommonTokenStream tokens =
                        new CommonTokenStream(lexer);

                JavaScriptParser parser =
                        new JavaScriptParser(tokens);

                JavaScriptParser.ExpressionContext tree =
                        parser.expression();

                if (parser.getNumberOfSyntaxErrors() > 0) {

                    System.out.println("FAILED: Syntax Error");
                    failed++;
                    continue;
                }

                if (tokens.LA(1) != Token.EOF) {

                    System.out.println("FAILED: Remaining input");
                    failed++;
                    continue;
                }

                ASTBuilderVisitor visitor =
                        new ASTBuilderVisitor();

                ASTNode ast = visitor.visit(tree);

                if (ast == null) {

                    System.out.println("FAILED: AST is null");
                    failed++;
                    continue;
                }

                System.out.print(ast.prettyPrint(""));

                System.out.println("PASSED");
                passed++;

            } catch (Exception e) {

                System.out.println("FAILED: " + e);
                failed++;
            }
        }

        System.out.println("============================");
        System.out.println("Total tests: " + tests.length);
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("============================");
    }
}
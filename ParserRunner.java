
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ParserRunner {

    public static void run(String fileName) throws IOException {
        String input = Files.readString(Path.of(fileName));

        JavaScriptLexer lexer = new JavaScriptLexer(CharStreams.fromString(input));
        lexer.removeErrorListeners();

        LexicalErrorListener lexicalErrorListener = new LexicalErrorListener();
        lexer.addErrorListener(lexicalErrorListener);

        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();

        List<String> lexicalErrors = new ArrayList<>(lexicalErrorListener.getErrors());

        for (Token token : tokens.getTokens()) {
            String tokenName = lexer.getVocabulary().getSymbolicName(token.getType());

            if (tokenName != null && isErrorToken(tokenName)) {
                lexicalErrors.add(
                        "Lexical Error at Line: " + token.getLine()
                                + ", Column: " + (token.getCharPositionInLine() + 1)
                                + " | " + tokenName
                                + " | " + printable(token.getText())
                );
            }
        }

        System.out.println("--- Lexical Errors: " + lexicalErrors.size() + " ---");

        for (String error : lexicalErrors) {
            System.out.println(error);
        }

        if (!lexicalErrors.isEmpty()) {
            return;
        }

        JavaScriptParser parser = new JavaScriptParser(tokens);
        parser.removeErrorListeners();

        ParserErrorListener parserErrorListener = new ParserErrorListener();
        parser.addErrorListener(parserErrorListener);

        ParseTree tree = parser.program();

        System.out.println("\n--- Syntax Errors: " + parserErrorListener.getErrors().size() + " ---");

        for (String error : parserErrorListener.getErrors()) {
            System.out.println(error);
        }

        // Stop if there are syntax errors
        if (parserErrorListener.hasErrors()) {
            return;
        }

        // Print the parse tree only when syntax is valid
        System.out.println("\n--- Parse Tree ---");
        System.out.println(tree.toStringTree(parser));

        // Async and Generator semantic checks
        AsyncChecker checker = new AsyncChecker();
        ParseTreeWalker.DEFAULT.walk(checker, tree);

        // Control flow semantic checks
        ControlFlowChecker flowChecker = new ControlFlowChecker();
        ParseTreeWalker.DEFAULT.walk(flowChecker, tree);

        // Combine semantic errors
        List<String> semanticErrors = new ArrayList<>(checker.getErrors());
        semanticErrors.addAll(flowChecker.getErrors());

        System.out.println("\n--- Semantic Errors: " + semanticErrors.size() + " ---");

        for (String error : semanticErrors) {
            System.out.println(error);
        }
    }

    private static boolean isErrorToken(String name) {
        return name.startsWith("INVALID_")
                || name.startsWith("UNTERMINATED_");
    }

    private static String printable(String text) {
        if (text == null) {
            return "";
        }

        return text.replace("\r", "\\r")
                .replace("\n", "\\n")
                .replace("\t", "\\t");
    }
}

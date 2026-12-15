import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ParserRunner {

    public static void run(String fileName) throws IOException {
        String input = Files.readString(Path.of(fileName));

        JavaScriptLexer lexer = new JavaScriptLexer(CharStreams.fromString(input));
        lexer.removeErrorListeners();
        LexicalErrorListener lexicalErrorListener = new LexicalErrorListener();
        lexer.addErrorListener(lexicalErrorListener);

        CommonTokenStream tokens = new CommonTokenStream(lexer);
        JavaScriptParser parser = new JavaScriptParser(tokens);
        parser.removeErrorListeners();
        ParserErrorListener parserErrorListener = new ParserErrorListener();
        parser.addErrorListener(parserErrorListener);

        ParseTree tree = parser.program();

        System.out.println("--- Parse Tree ---");
        System.out.println(tree.toStringTree(parser));

        if (!lexicalErrorListener.getErrors().isEmpty()) {
            System.out.println("\n--- Lexical Errors: " + lexicalErrorListener.getErrors().size() + " ---");
            for (String error : lexicalErrorListener.getErrors()) {
                System.out.println(error);
            }
        }

        System.out.println("\n--- Syntax Errors: " + parserErrorListener.getErrors().size() + " ---");
        for (String error : parserErrorListener.getErrors()) {
            System.out.println(error);
        }

       // if (parserErrorListener.getErrors().isEmpty()) {
            AsyncChecker checker = new AsyncChecker();
            ParseTreeWalker.DEFAULT.walk(checker, tree);

            System.out.println("\n--- Semantic Errors: " + checker.getErrors().size() + " ---");
            for (String error : checker.getErrors()) {
                System.out.println(error);
            //}
        }
    }
}
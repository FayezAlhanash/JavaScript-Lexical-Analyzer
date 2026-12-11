import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Token;

import java.util.ArrayList;
import java.util.List;

public class ParserErrorListener extends BaseErrorListener {

    private final List<String> errors = new ArrayList<>();

    @Override
    public void syntaxError(
            Recognizer<?, ?> recognizer,
            Object offendingSymbol,
            int line,
            int charPositionInLine,
            String msg,
            RecognitionException e) {

        String tokenInfo = "";
        if (offendingSymbol instanceof Token token) {
            tokenInfo = " (near '" + token.getText() + "')";
        }

        errors.add(
                "Syntax Error at Line: " + line
                        + ", Column: " + (charPositionInLine + 1)
                        + tokenInfo
                        + " | " + msg
        );
    }

    public List<String> getErrors() {
        return errors;
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }
}
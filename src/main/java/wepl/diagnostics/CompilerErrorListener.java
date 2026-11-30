package wepl.diagnostics;

import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Lexer;

// Receives errors from ANTLR and sends them to the error collector.
public class CompilerErrorListener extends BaseErrorListener {

    private final ErrorCollector errorCollector;
    private final String file;

    public CompilerErrorListener(ErrorCollector errorCollector, String file) {

        this.errorCollector = errorCollector;
        this.file = file;
    }

    // This method is called when ANTLR finds an error.
    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
            int line, int charPositionInLine, String msg, RecognitionException e) {

        String stage;
        String code;

        // Check which compiler stage reported the error.
        if (recognizer instanceof Lexer) {
            stage = "LEXER";
            code = "LEX001";
        } else {
            stage = "PARSER";
            code = "SYN001";
        }

        // Create a diagnostic using the error information.
        Diagnostic diagnostic = new Diagnostic(stage, code, "ERROR", msg,
                file, line, charPositionInLine
        );

        // Save the error for later use.
        errorCollector.add(diagnostic);
    }
}
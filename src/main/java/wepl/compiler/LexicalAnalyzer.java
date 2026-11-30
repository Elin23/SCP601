package wepl.compiler;

import wepl.lexer.WePLLexer;
import wepl.diagnostics.Diagnostic;
import wepl.diagnostics.ErrorCollector;
import wepl.diagnostics.CompilerErrorListener;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;
import java.io.IOException;

// Manages the lexical analysis process.
public class LexicalAnalyzer {

    public CommonTokenStream analyze(String filePath, ErrorCollector errorCollector) throws IOException {

        // Read the source file and create the lexer.
        CharStream input = CharStreams.fromFileName(filePath);
        WePLLexer lexer = new WePLLexer(input);

        // Use our own error listener instead of the default one.
        lexer.removeErrorListeners();

        lexer.addErrorListener(new CompilerErrorListener(errorCollector, filePath));

        // Collect all tokens from the source file.
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();

        // Check tokens for special lexical errors.
        for (Token token : tokens.getTokens()) {
            checkTokenError(token, filePath, errorCollector);
        }

        return tokens;
    }

    // Check error tokens and save their information.
    private void checkTokenError(Token token, String filePath, ErrorCollector errorCollector) {
        String code;
        String message;

        switch (token.getType()) {

            case WePLLexer.UNTERMINATED_STRING:
                code = "LEX002";
                message = "Unterminated string literal";
                break;

            case WePLLexer.INVALID_ESCAPE:
                code = "LEX003";
                message = "Invalid escape sequence";
                break;

            case WePLLexer.UNTERMINATED_COMMENT:
                code = "LEX004";
                message = "Unterminated block comment";
                break;

            default:
                return;
        }

        // Add the detected error to the collector.
        errorCollector.add(new Diagnostic("LEXER", code, "ERROR", message,
                filePath, token.getLine(), token.getCharPositionInLine()
        ));
    }
}
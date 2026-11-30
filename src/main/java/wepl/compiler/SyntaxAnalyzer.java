package wepl.compiler;

import org.antlr.v4.runtime.CommonTokenStream;
import wepl.parser.WePLParser;
import wepl.diagnostics.ErrorCollector;
import wepl.diagnostics.CompilerErrorListener;

public class SyntaxAnalyzer {

    public WePLParser.ProgramContext analyze(CommonTokenStream tokens, String filePath, ErrorCollector errorCollector) {

        WePLParser parser = new WePLParser(tokens);

        // Use our error listener instead of the default one.
        parser.removeErrorListeners();
        parser.addErrorListener(new CompilerErrorListener(errorCollector, filePath));

        // Start parsing from the program rule.
        return parser.program();
    }
}
package wepl.cli;

import wepl.compiler.LexicalAnalyzer;
import wepl.compiler.SyntaxAnalyzer;
import wepl.lexer.WePLLexer;
import wepl.parser.WePLParser;
import wepl.diagnostics.Diagnostic;
import wepl.diagnostics.ErrorCollector;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;

import java.io.IOException;
import java.util.Arrays;
import wepl.ast.ASTBuilder;
import wepl.ast.ProgramNode;
import wepl.ast.ASTPrinter;

public class Main {

    public static void main(String[] args) throws IOException {

        String filePath = args.length > 0 ? args[0] : "examples/valid/basic.wepl";

        ErrorCollector errorCollector = new ErrorCollector();
        LexicalAnalyzer lexicalAnalyzer = new LexicalAnalyzer();

        CommonTokenStream tokens = lexicalAnalyzer.analyze(filePath, errorCollector);

        for (Token token : tokens.getTokens()) {
            String type = WePLLexer.VOCABULARY.getSymbolicName(token.getType());

            System.out.println("Type: " + type + " | Text: " + token.getText() + " | Line: " + token.getLine()
                    + " | Column: " + token.getCharPositionInLine());
        }

        // Stop if there are lexical errors.
        if (errorCollector.hasErrors()) {
            System.out.println("\nLexical Errors:");

            for (Diagnostic diagnostic : errorCollector.getDiagnostics()) {
                System.out.println(diagnostic);
            }

            System.out.println("\nLexical analysis failed.");
            System.out.println("Error count: " + errorCollector.getErrorCount());
            System.exit(1);
        }

        System.out.println("\nLexical analysis completed successfully.");

        // Run only the lexer when needed.
        if (args.length > 1 && args[1].equals("--lexer")) {
            return;
        }

        SyntaxAnalyzer syntaxAnalyzer = new SyntaxAnalyzer();
        WePLParser.ProgramContext tree = syntaxAnalyzer.analyze(tokens, filePath, errorCollector);

        if (errorCollector.hasErrors()) {
            System.out.println("\nSyntax Errors:");

            for (Diagnostic diagnostic : errorCollector.getDiagnostics()) {
                System.out.println(diagnostic);
            }

            System.out.println("\nSyntax analysis failed.");
            System.out.println("Error count: " + errorCollector.getErrorCount());
            System.exit(1);
        }

        // Print the parse tree using the grammar rule names.
        System.out.println("\nParse Tree:");
        System.out.println(tree.toStringTree(Arrays.asList(WePLParser.ruleNames)));

        System.out.println("\nSyntax analysis completed successfully.");

        // Build the AST after syntax analysis.
        ASTBuilder astBuilder = new ASTBuilder();
        ProgramNode ast = astBuilder.build(tree);

        ASTPrinter astPrinter = new ASTPrinter();

        System.out.println("\nAST:");
        System.out.print(astPrinter.print(ast));

        System.out.println("\nAST built successfully.");
    }
}
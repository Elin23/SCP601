package wepl.ast;

import java.util.List;

public class BlockNode extends Statement {

    private final List<Statement> statements;

    public BlockNode(int line, int column, List<Statement> statements) {
        super(line, column);
        this.statements = List.copyOf(statements);
    }

    public List<Statement> getStatements() {
        return statements;
    }
}

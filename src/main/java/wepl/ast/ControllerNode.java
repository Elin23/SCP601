package wepl.ast;

import java.util.List;

public class ControllerNode extends AstNode {

    private final String name;
    private final String pageName;
    private final List<Statement> statements;

    public ControllerNode(int line, int column, String name, String pageName, List<Statement> statements) {
        super(line, column);
        this.name = name;
        this.pageName = pageName;
        this.statements = List.copyOf(statements);
    }

    public String getName() {
        return name;
    }

    public String getPageName() {
        return pageName;
    }

    public List<Statement> getStatements() {
        return statements;
    }
}

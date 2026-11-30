package wepl.ast;

public class IdentifierNode extends Expression {

    private final String name;

    public IdentifierNode(int line, int column, String name) {
        super(line, column);
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

package wepl.ast;

public class VariableDeclNode extends Statement {

    private final String type;
    private final String name;
    private final Expression initialValue;

    public VariableDeclNode(int line, int column, String type, String name, Expression initialValue) {
        super(line, column);
        this.type = type;
        this.name = name;
        this.initialValue = initialValue;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public Expression getInitialValue() {
        return initialValue;
    }
}

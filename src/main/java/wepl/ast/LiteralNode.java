package wepl.ast;

public class LiteralNode extends Expression {

    private final String type;
    private final String value;

    public LiteralNode(int line, int column, String type, String value) {
        super(line, column);
        this.type = type;
        this.value = value;
    }

    public String getType() {
        return type;
    }

    public String getValue() {
        return value;
    }
}

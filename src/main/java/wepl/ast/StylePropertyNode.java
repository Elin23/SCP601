package wepl.ast;

public class StylePropertyNode extends AstNode {

    private final String name;
    private final String value;
    private final String valueType;

    public StylePropertyNode(int line, int column, String name, String value, String valueType) {
        super(line, column);
        this.name = name;
        this.value = value;
        this.valueType = valueType;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    public String getValueType() {
        return valueType;
    }
}

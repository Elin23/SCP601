package wepl.ast;

public class AssignmentNode extends Statement {

    private final String name;
    private final Expression value;

    public AssignmentNode(int line, int column, String name, Expression value) {
        super(line, column);
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public Expression getValue() {
        return value;
    }
}

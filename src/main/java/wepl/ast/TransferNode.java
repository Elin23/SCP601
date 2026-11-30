package wepl.ast;

public class TransferNode extends Statement {

    private final String kind;
    private final String pageName;
    private final String variableName;
    private final Expression value;

    public TransferNode(int line, int column, String kind, String pageName, String variableName,
                        Expression value) {
        super(line, column);
        this.kind = kind;
        this.pageName = pageName;
        this.variableName = variableName;
        this.value = value;
    }

    public String getKind() {
        return kind;
    }

    public String getPageName() {
        return pageName;
    }

    public String getVariableName() {
        return variableName;
    }

    public Expression getValue() {
        return value;
    }
}

package wepl.ast;

public class GoNode extends Statement {

    private final String pageName;

    public GoNode(int line, int column, String pageName) {
        super(line, column);
        this.pageName = pageName;
    }

    public String getPageName() {
        return pageName;
    }
}

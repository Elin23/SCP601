package wepl.ast;

public class LayoutSettingNode extends AstNode {

    private final String layoutType;

    public LayoutSettingNode(int line, int column, String layoutType) {
        super(line, column);
        this.layoutType = layoutType;
    }

    public String getLayoutType() {
        return layoutType;
    }
}

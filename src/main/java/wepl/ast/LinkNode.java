package wepl.ast;

public class LinkNode extends ElementNode {

    private final String name;
    private final String pageName;
    private final String label;
    private final StyleNode style;

    public LinkNode(int line, int column, String name, String pageName, String label, StyleNode style) {
        super(line, column);
        this.name = name;
        this.pageName = pageName;
        this.label = label;
        this.style = style;
    }

    public String getName() {
        return name;
    }

    public String getPageName() {
        return pageName;
    }

    public String getLabel() {
        return label;
    }

    public StyleNode getStyle() {
        return style;
    }
}

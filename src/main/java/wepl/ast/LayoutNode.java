package wepl.ast;

import java.util.List;

public class LayoutNode extends ElementNode {

    private final String layoutType;
    private final List<ElementNode> elements;

    public LayoutNode(int line, int column, String layoutType, List<ElementNode> elements) {
        super(line, column);
        this.layoutType = layoutType;
        this.elements = List.copyOf(elements);
    }

    public String getLayoutType() {
        return layoutType;
    }

    public List<ElementNode> getElements() {
        return elements;
    }
}

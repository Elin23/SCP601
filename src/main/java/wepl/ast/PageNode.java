package wepl.ast;

import java.util.List;

public class PageNode extends AstNode {

    private final String name;
    private final String parentName;
    private final String title;
    private final List<ElementNode> elements;

    public PageNode(int line, int column, String name, String parentName, String title,
                    List<ElementNode> elements) {
        super(line, column);
        this.name = name;
        this.parentName = parentName;
        this.title = title;
        this.elements = List.copyOf(elements);
    }

    public String getName() {
        return name;
    }

    public String getParentName() {
        return parentName;
    }

    public String getTitle() {
        return title;
    }

    public List<ElementNode> getElements() {
        return elements;
    }
}

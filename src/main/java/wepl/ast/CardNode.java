package wepl.ast;

import java.util.List;

public class CardNode extends ElementNode {

    private final String name;
    private final List<ElementNode> elements;

    public CardNode(int line, int column, String name, List<ElementNode> elements) {
        super(line, column);
        this.name = name;
        this.elements = List.copyOf(elements);
    }

    public String getName() {
        return name;
    }

    public List<ElementNode> getElements() {
        return elements;
    }
}

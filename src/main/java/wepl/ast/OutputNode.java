package wepl.ast;

import java.util.List;

public class OutputNode extends ElementNode {

    private final String type;
    private final String name;
    private final List<ElementPropertyNode> properties;
    private final List<StyleNode> styles;

    public OutputNode(int line, int column, String type, String name, List<ElementPropertyNode> properties,
                      List<StyleNode> styles) {
        super(line, column);
        this.type = type;
        this.name = name;
        this.properties = List.copyOf(properties);
        this.styles = List.copyOf(styles);
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public List<ElementPropertyNode> getProperties() {
        return properties;
    }

    public List<StyleNode> getStyles() {
        return styles;
    }
}

package wepl.ast;

import java.util.List;

public class StyleNode extends ElementNode {

    private final List<StylePropertyNode> properties;

    public StyleNode(int line, int column, List<StylePropertyNode> properties) {
        super(line, column);
        this.properties = List.copyOf(properties);
    }

    public List<StylePropertyNode> getProperties() {
        return properties;
    }
}

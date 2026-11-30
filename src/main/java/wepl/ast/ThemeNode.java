package wepl.ast;

import java.util.List;

public class ThemeNode extends AstNode {

    private final String name;
    private final List<StylePropertyNode> properties;

    public ThemeNode(int line, int column, String name, List<StylePropertyNode> properties) {
        super(line, column);
        this.name = name;
        this.properties = List.copyOf(properties);
    }

    public String getName() {
        return name;
    }

    public List<StylePropertyNode> getProperties() {
        return properties;
    }
}

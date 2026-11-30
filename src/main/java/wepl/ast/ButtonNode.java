package wepl.ast;

import java.util.List;

public class ButtonNode extends ElementNode {

    private final String name;
    private final List<ElementPropertyNode> properties;
    private final List<EventNode> events;
    private final List<StyleNode> styles;

    public ButtonNode(int line, int column, String name, List<ElementPropertyNode> properties,
                      List<EventNode> events, List<StyleNode> styles) {
        super(line, column);
        this.name = name;
        this.properties = List.copyOf(properties);
        this.events = List.copyOf(events);
        this.styles = List.copyOf(styles);
    }

    public String getName() {
        return name;
    }

    public List<ElementPropertyNode> getProperties() {
        return properties;
    }

    public List<EventNode> getEvents() {
        return events;
    }

    public List<StyleNode> getStyles() {
        return styles;
    }
}

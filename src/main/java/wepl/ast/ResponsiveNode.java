package wepl.ast;

import java.util.List;

// The breakpoint value is checked during semantic analysis.
public class ResponsiveNode extends ElementNode {

    private final String breakpoint;
    private final List<LayoutSettingNode> layouts;
    private final List<StyleNode> styles;

    public ResponsiveNode(int line, int column, String breakpoint, List<LayoutSettingNode> layouts,
                          List<StyleNode> styles) {
        super(line, column);
        this.breakpoint = breakpoint;
        this.layouts = List.copyOf(layouts);
        this.styles = List.copyOf(styles);
    }

    public String getBreakpoint() {
        return breakpoint;
    }

    public List<LayoutSettingNode> getLayouts() {
        return layouts;
    }

    public List<StyleNode> getStyles() {
        return styles;
    }
}

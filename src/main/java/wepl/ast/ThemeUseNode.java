package wepl.ast;

public class ThemeUseNode extends ElementNode {

    private final String themeName;

    public ThemeUseNode(int line, int column, String themeName) {
        super(line, column);
        this.themeName = themeName;
    }

    public String getThemeName() {
        return themeName;
    }
}

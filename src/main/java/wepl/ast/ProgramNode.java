package wepl.ast;

import java.util.List;

public class ProgramNode extends AstNode {

    private final String name;
    private final String startPage;
    private final List<PageNode> pages;
    private final List<ControllerNode> controllers;
    private final List<ThemeNode> themes;

    public ProgramNode(int line, int column, String name, String startPage, List<PageNode> pages,
                       List<ControllerNode> controllers, List<ThemeNode> themes) {
        super(line, column);
        this.name = name;
        this.startPage = startPage;
        this.pages = List.copyOf(pages);
        this.controllers = List.copyOf(controllers);
        this.themes = List.copyOf(themes);
    }

    public String getName() {
        return name;
    }

    public String getStartPage() {
        return startPage;
    }

    public List<PageNode> getPages() {
        return pages;
    }

    public List<ControllerNode> getControllers() {
        return controllers;
    }

    public List<ThemeNode> getThemes() {
        return themes;
    }
}

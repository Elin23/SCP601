package wepl.ast;

public class EventNode extends AstNode {

    private final String type;
    private final String controllerName;

    public EventNode(int line, int column, String type, String controllerName) {
        super(line, column);
        this.type = type;
        this.controllerName = controllerName;
    }

    public String getType() {
        return type;
    }

    public String getControllerName() {
        return controllerName;
    }
}

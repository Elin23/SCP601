package wepl.ast;

import java.util.List;

public class DataNode extends ElementNode {

    private final List<VariableDeclNode> variables;

    public DataNode(int line, int column, List<VariableDeclNode> variables) {
        super(line, column);
        this.variables = List.copyOf(variables);
    }

    public List<VariableDeclNode> getVariables() {
        return variables;
    }
}

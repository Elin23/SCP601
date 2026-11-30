package wepl.ast;

import java.util.List;

// Most properties have one value. Options can have several values.
public class ElementPropertyNode extends AstNode {

    private final String name;
    private final List<Expression> values;

    public ElementPropertyNode(int line, int column, String name, List<Expression> values) {
        super(line, column);
        this.name = name;
        this.values = List.copyOf(values);
    }

    public String getName() {
        return name;
    }

    public List<Expression> getValues() {
        return values;
    }
}

package wepl.ast;

public class UnaryExpression extends Expression {

    private final String operator;
    private final Expression operand;

    public UnaryExpression(int line, int column, String operator, Expression operand) {
        super(line, column);
        this.operator = operator;
        this.operand = operand;
    }

    public String getOperator() {
        return operator;
    }

    public Expression getOperand() {
        return operand;
    }
}

package wepl.ast;

public class BinaryExpression extends Expression {

    private final String operator;
    private final Expression left;
    private final Expression right;

    public BinaryExpression(int line, int column, String operator, Expression left, Expression right) {
        super(line, column);
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    public String getOperator() {
        return operator;
    }

    public Expression getLeft() {
        return left;
    }

    public Expression getRight() {
        return right;
    }
}

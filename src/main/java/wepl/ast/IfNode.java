package wepl.ast;

public class IfNode extends Statement {

    private final Expression condition;
    private final BlockNode thenBlock;
    private final Statement elseBranch;

    public IfNode(int line, int column, Expression condition, BlockNode thenBlock, Statement elseBranch) {
        super(line, column);
        this.condition = condition;
        this.thenBlock = thenBlock;
        this.elseBranch = elseBranch;
    }

    public Expression getCondition() {
        return condition;
    }

    public BlockNode getThenBlock() {
        return thenBlock;
    }

    public Statement getElseBranch() {
        return elseBranch;
    }
}

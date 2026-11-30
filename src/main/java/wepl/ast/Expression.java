package wepl.ast;
public abstract class Expression extends AstNode {
    public Expression(int line, int column) {
        super(line, column);
    }
}

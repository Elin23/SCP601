package wepl.ast;
public abstract class Statement extends AstNode {
    public Statement(int line, int column) {
        super(line, column);
    }
}

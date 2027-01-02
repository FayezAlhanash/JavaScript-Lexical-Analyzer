package ast;

public class TryStatement extends ASTNode {
    private final ASTNode block, handler, finalizer;

    public TryStatement(ASTNode block, ASTNode handler, ASTNode finalizer) {
        this.block = block;
        this.handler = handler;
        this.finalizer = finalizer;
    }

    @Override
    public String prettyPrint(String indent) {
        String s = indent + "TryStatement\n"
                + indent + "  block:\n" + block.prettyPrint(indent + "    ");
        if (handler != null) s += indent + "  handler:\n" + handler.prettyPrint(indent + "    ");
        if (finalizer != null) s += indent + "  finalizer:\n" + finalizer.prettyPrint(indent + "    ");
        return s;
    }
}
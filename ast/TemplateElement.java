package ast;

public class TemplateElement extends ASTNode {

    private final String raw;
    private final String cooked;
    private final boolean tail;

    public TemplateElement(String raw,
                           String cooked,
                           boolean tail) {
        this.raw = raw;
        this.cooked = cooked;
        this.tail = tail;
    }

    @Override
    public String prettyPrint(String indent) {
        return indent + "TemplateElement\n"
                + indent + "  raw: " + raw + "\n"
                + indent + "  cooked: " + cooked + "\n"
                + indent + "  tail: " + tail + "\n";
    }
}
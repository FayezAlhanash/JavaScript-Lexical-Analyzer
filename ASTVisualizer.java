import ast.ASTNode;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class ASTVisualizer {

    private final StringBuilder dot = new StringBuilder();
    private int counter = 0;

    private String addNode(ASTNode node) {

        String id = "n" + counter++;

        dot.append(id)
                .append(" [label=\"")
                .append(node.getClass().getSimpleName())
                .append("\"];\n");

        for (Field field : node.getClass().getDeclaredFields()) {

            if (Modifier.isStatic(field.getModifiers())) {
                continue;
            }

            field.setAccessible(true);

            try {
                Object value = field.get(node);

                if (value instanceof ASTNode child) {

                    connect(id, addNode(child), field.getName());

                } else if (value instanceof Iterable<?> list) {

                    int index = 0;

                    for (Object item : list) {

                        String childId;

                        if (item instanceof ASTNode child) {
                            childId = addNode(child);
                        } else {
                            childId = addValue(item);
                        }

                        connect(id, childId,
                                field.getName() + "[" + index++ + "]");
                    }

                } else {
                    connect(id, addValue(value), field.getName());
                }

            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }

        return id;
    }

    private String addValue(Object value) {

        String id = "n" + counter++;

        dot.append(id)
                .append(" [shape=ellipse, label=\"")
                .append(escape(String.valueOf(value)))
                .append("\"];\n");

        return id;
    }

    private void connect(String parent, String child, String label) {

        dot.append(parent)
                .append(" -> ")
                .append(child)
                .append(" [label=\"")
                .append(escape(label))
                .append("\"];\n");
    }

    private String escape(String text) {
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n");
    }

    public void generate(Iterable<ASTNode> nodes)
            throws IOException, InterruptedException {

        dot.setLength(0);
        counter = 0;

        dot.append("digraph AST {\n");
        dot.append("node [shape=box, style=rounded];\n");

        dot.append("root [label=\"AST Test\"];\n");

        for (ASTNode node : nodes) {
            if (node != null) {
                connect("root", addNode(node), "");
            }
        }

        dot.append("}\n");

        Files.writeString(Path.of("ast.dot"), dot.toString());

        Process process = new ProcessBuilder(
                "dot", "-Tsvg", "ast.dot", "-o", "ast.svg"
        ).inheritIO().start();

        if (process.waitFor() != 0) {
            throw new IOException("Graphviz failed");
        }

        System.out.println("AST image generated: ast.svg");
    }
}
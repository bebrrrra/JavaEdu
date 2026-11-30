package block5.lab24.task3;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class TextDocument implements IDocument {
    private final JTextArea textArea;
    private final JScrollPane component;
    private Path path;
    private String savedText;

    public TextDocument(Path path, String text) {
        this.path = path;
        textArea = new JTextArea(text, 24, 72);
        textArea.setCaretPosition(0);
        component = new JScrollPane(textArea);
        savedText = textArea.getText();
    }

    @Override
    public JComponent getComponent() {
        return component;
    }

    @Override
    public Path getPath() {
        return path;
    }

    @Override
    public boolean isModified() {
        return !savedText.equals(textArea.getText());
    }

    @Override
    public void save(Path path) throws IOException {
        String text = textArea.getText();
        Files.writeString(path, text, StandardCharsets.UTF_8);
        this.path = path;
        savedText = text;
    }
}

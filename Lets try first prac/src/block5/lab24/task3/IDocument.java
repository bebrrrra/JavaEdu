package block5.lab24.task3;

import java.io.IOException;
import java.nio.file.Path;
import javax.swing.JComponent;

public interface IDocument {
    JComponent getComponent();

    Path getPath();

    boolean isModified();

    void save(Path path) throws IOException;
}

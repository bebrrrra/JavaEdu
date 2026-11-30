package block5.lab24.task3;

import java.io.IOException;
import java.nio.file.Path;

public interface ICreateDocument {
    IDocument createNew();

    IDocument createOpen(Path path) throws IOException;
}

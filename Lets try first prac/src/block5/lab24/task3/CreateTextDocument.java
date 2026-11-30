package block5.lab24.task3;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class CreateTextDocument implements ICreateDocument {
    @Override
    public IDocument createNew() {
        return new TextDocument(null, "");
    }

    @Override
    public IDocument createOpen(Path path) throws IOException {
        return new TextDocument(path, Files.readString(path, StandardCharsets.UTF_8));
    }
}

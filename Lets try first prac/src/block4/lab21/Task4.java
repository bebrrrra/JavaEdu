package block4.lab21;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class Task4 {
    public static void main(String[] args) {
        Path directory = Path.of(".");

        try (Stream<Path> paths = Files.list(directory)) {
            List<Path> elements = paths.toList();

            for (int i = 0; i < Math.min(5, elements.size()); i++) {
                System.out.println(elements.get(i).getFileName());
            }
        } catch (IOException e) {
            System.out.println("Не удалось прочитать каталог: " + e.getMessage());
        }
    }
}
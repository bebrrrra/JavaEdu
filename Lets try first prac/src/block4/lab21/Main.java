package block4.lab21;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    // Задание 1: преобразование массива любого ссылочного типа в список.
    public static <T> List<T> arrayToList(T[] array) {
        List<T> result = new ArrayList<>();
        for (T element : array) {
            result.add(element);
        }
        return result;
    }

    // Задание 4: получение содержимого каталога и вывод первых 5 элементов.
    public static List<Path> printFirstFiveFiles(Path directory) throws IOException {
        if (!Files.isDirectory(directory)) {
            throw new IllegalArgumentException("Это не каталог: " + directory);
        }

        List<Path> entries = new ArrayList<>();
        try (Stream<Path> paths = Files.list(directory)) {
            paths.sorted().forEach(entries::add);
        }

        System.out.println("Содержимое каталога " + directory.toAbsolutePath() + ":");
        for (int i = 0; i < Math.min(5, entries.size()); i++) {
            System.out.println(entries.get(i).getFileName());
        }
        return entries;
    }

    public static void main(String[] args) throws IOException {
        // Задание 1
        String[] words = {"один", "два", "три"};
        Integer[] numbers = {Integer.valueOf(10),
                Integer.valueOf(20), Integer.valueOf(30)};
        System.out.println("Строки: " + arrayToList(words));
        System.out.println("Числа: " + arrayToList(numbers));

        // Задания 2 и 3
        GenericArray<String> stringArray = new GenericArray<>(words);
        GenericArray<Integer> numberArray = new GenericArray<>(numbers);
        System.out.println("Элемент строкового массива с индексом 1: " + stringArray.get(1));
        System.out.println("Элемент числового массива с индексом 2: " + numberArray.get(2));

        // Для примитивов применяются классы-обёртки: Integer вместо int, Long вместо long.
        GenericArray<Long> longArray = new GenericArray<>(new Long[]{Long.valueOf(100L), Long.valueOf(200L)});
        System.out.println("Элемент массива Long с индексом 0: " + longArray.get(0));

        // Задание 4: если путь не передан, используем текущую папку проекта.
        Path directory = args.length > 0 ? Path.of(args[0]) : Path.of(".");
        printFirstFiveFiles(directory);
    }
}

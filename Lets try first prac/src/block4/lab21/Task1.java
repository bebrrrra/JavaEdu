package block4.lab21;

import java.util.ArrayList;
import java.util.List;

public class Task1 {
    public static <T> List<T> arrayToList(T[] array) {
        List<T> list = new ArrayList<>();

        for (T element : array) {
            list.add(element);
        }

        return list;
    }

    public static void main(String[] args) {
        String[] words = {"Привет", "мир"};
        Integer[] numbers = {1, 2, 3};

        System.out.println(arrayToList(words));
        System.out.println(arrayToList(numbers));
    }
}

package block4.lab21;

public class Task3 {
    public static <T> T getElement(T[] array, int index) {
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Неверный индекс: " + index);
        }
        return array[index];
    }

    public static void main(String[] args) {
        String[] words = {"первый", "второй", "третий"};

        System.out.println(getElement(words, 1)); // второй
    }
}

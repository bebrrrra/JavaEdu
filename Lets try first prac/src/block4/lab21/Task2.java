package block4.lab21;

public class Task2 {
    static class GenericArray<T> {
        private final T[] elements;

        public GenericArray(T[] elements) {
            this.elements = elements;
        }

        public void printElements() {
            for (T element : elements) {
                System.out.println(element);
            }
        }
    }

    public static void main(String[] args) {
        GenericArray<Integer> numbers =
                new GenericArray<>(new Integer[]{1, 2, 3});

        GenericArray<String> words =
                new GenericArray<>(new String[]{"один", "два"});

        numbers.printElements();
        words.printElements();
    }
}
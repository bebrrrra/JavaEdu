package block4.lab20;

class MinMax<T extends Comparable<? super T>> {
    private final T[] array;

    public MinMax(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        for (T element : array) {
            if (element == null) {
                throw new IllegalArgumentException("Array must not contain null");
            }
        }
        this.array = array.clone();
    }

    public T min() {
        T result = array[0];
        for (T element : array) {
            if (element.compareTo(result) < 0) result = element;
        }
        return result;
    }

    public T max() {
        T result = array[0];
        for (T element : array) {
            if (element.compareTo(result) > 0) result = element;
        }
        return result;
    }
}

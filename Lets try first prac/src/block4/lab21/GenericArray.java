package block4.lab21;

class GenericArray<T> {
    private final T[] elements;

    public GenericArray(T[] elements) {
        this.elements = elements.clone();
    }

    public T get(int index) {
        if (index < 0 || index >= elements.length) {
            throw new IndexOutOfBoundsException("Неверный индекс: " + index);
        }
        return elements[index];
    }
}

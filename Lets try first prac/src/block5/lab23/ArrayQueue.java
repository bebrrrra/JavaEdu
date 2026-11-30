package block5.lab23;

import java.util.Arrays;

/**
 * Кольцевая очередь. Инвариант: 0 <= size() <= elements.length,
 * head — допустимый индекс. Элемент с номером i в порядке FIFO
 * лежит в elements[(head + i) % elements.length]. Свободные ячейки равны null.
 */
public final class ArrayQueue<T> extends AbstractQueue<T> {
    private Object[] elements = new Object[8];
    private int head;

    @Override
    protected void addLast(T element) {
        if (size() == elements.length) {
            grow();
        }
        elements[indexAt(size())] = element;
    }

    @Override
    @SuppressWarnings("unchecked")
    protected T first() {
        return (T) elements[head];
    }

    @Override
    protected void removeFirst() {
        elements[head] = null;
        head = indexAt(1);
    }

    @Override
    protected void clearStorage() {
        Arrays.fill(elements, null);
        head = 0;
    }

    private int indexAt(int offset) {
        return (int) (((long) head + offset) % elements.length);
    }

    private void grow() {
        Object[] expanded = new Object[Math.multiplyExact(elements.length, 2)];
        int firstPart = elements.length - head;
        System.arraycopy(elements, head, expanded, 0, firstPart);
        System.arraycopy(elements, 0, expanded, firstPart, head);
        elements = expanded;
        head = 0;
    }
}

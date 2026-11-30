package block5.lab23;

/**
 * Каждый экземпляр хранит независимую кольцевую очередь.
 * Контракт операций задан в Queue. Дополнительное предусловие: queue != null.
 */
public final class ArrayQueueADT<T> {
    private final ArrayQueue<T> elements = new ArrayQueue<>();

    public static <T> void enqueue(ArrayQueueADT<T> queue, T element) {
        queue.elements.enqueue(element);
    }

    public static <T> T element(ArrayQueueADT<T> queue) {
        return queue.elements.element();
    }

    public static <T> T dequeue(ArrayQueueADT<T> queue) {
        return queue.elements.dequeue();
    }

    public static int size(ArrayQueueADT<?> queue) {
        return queue.elements.size();
    }

    public static boolean isEmpty(ArrayQueueADT<?> queue) {
        return queue.elements.isEmpty();
    }

    public static void clear(ArrayQueueADT<?> queue) {
        queue.elements.clear();
    }
}

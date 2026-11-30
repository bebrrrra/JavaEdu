package block5.lab23;

/** Один общий экземпляр кольцевой очереди. Контракт операций задан в Queue. */
public final class ArrayQueueModule {
    private static final ArrayQueue<Object> ELEMENTS = new ArrayQueue<>();

    private ArrayQueueModule() {
    }

    public static void enqueue(Object element) {
        ELEMENTS.enqueue(element);
    }

    public static Object element() {
        return ELEMENTS.element();
    }

    public static Object dequeue() {
        return ELEMENTS.dequeue();
    }

    public static int size() {
        return ELEMENTS.size();
    }

    public static boolean isEmpty() {
        return ELEMENTS.isEmpty();
    }

    public static void clear() {
        ELEMENTS.clear();
    }
}

package block5.lab23;

/**
 * Инвариант: цепочка из head содержит size() узлов, последний — tail.
 * В пустой очереди head и tail равны null.
 */
public final class LinkedQueue<T> extends AbstractQueue<T> {
    private Node<T> head;
    private Node<T> tail;

    @Override
    protected void addLast(T element) {
        Node<T> node = new Node<>(element);
        if (isEmpty()) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
    }

    @Override
    protected T first() {
        return head.element;
    }

    @Override
    protected void removeFirst() {
        head = head.next;
        if (head == null) {
            tail = null;
        }
    }

    @Override
    protected void clearStorage() {
        head = null;
        tail = null;
    }

    private static final class Node<T> {
        private final T element;
        private Node<T> next;

        private Node(T element) {
            this.element = element;
        }
    }
}

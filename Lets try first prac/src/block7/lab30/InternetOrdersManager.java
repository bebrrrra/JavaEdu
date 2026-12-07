package block7.lab30;

public class InternetOrdersManager implements OrdersManager {
    private QueueNode head;
    private QueueNode tail;
    private int size;

    public boolean add(Order order) {
        if (order == null) throw new IllegalArgumentException("Заказ не задан");
        QueueNode node = new QueueNode(order, tail);
        if (tail == null) head = node;
        else tail.next = node;
        tail = node;
        size++;
        return true;
    }

    public Order remove() {
        if (head == null) return null;
        Order order = head.value;
        head = head.next;
        if (head == null) tail = null;
        else head.prev = null;
        size--;
        return order;
    }

    public Order order() { return head == null ? null : head.value; }

    public Order[] getOrders() {
        Order[] orders = new Order[size];
        int i = 0;
        for (QueueNode node = head; node != null; node = node.next) orders[i++] = node.value;
        return orders;
    }

    @Override
    public int ordersQuantity() { return size; }

    private static final class QueueNode {
        private final Order value;
        private QueueNode prev;
        private QueueNode next;

        private QueueNode(Order value, QueueNode prev) {
            this.value = value;
            this.prev = prev;
        }
    }
}

package block7.lab29;

public class InternetOrder implements Order {
    private final ListNode head = new ListNode(null);
    private int size;

    public InternetOrder() {
        head.next = head;
        head.prev = head;
    }

    public InternetOrder(Item[] items) {
        this();
        for (Item item : items) add(item);
    }

    public boolean add(Item item) {
        if (item == null) throw new IllegalArgumentException("Позиция не задана");
        ListNode node = new ListNode(item);
        node.prev = head.prev;
        node.next = head;
        head.prev.next = node;
        head.prev = node;
        size++;
        return true;
    }

    public boolean remove(String name) { return removeMatching(name, null, false) != 0; }
    public int removeAll(String name) { return removeMatching(name, null, true); }

    protected final int removeMatching(String name, Item item, boolean all) {
        int removed = 0;
        for (ListNode node = head.next; node != head; node = node.next) {
            if (item != null ? item.equals(node.value) : node.value.getName().equals(name)) {
                node.prev.next = node.next;
                node.next.prev = node.prev;
                size--;
                removed++;
                if (!all) break;
            }
        }
        return removed;
    }

    public int itemsQuantity() { return size; }

    public Item[] getItems() {
        Item[] items = new Item[size];
        int i = 0;
        for (ListNode node = head.next; node != head; node = node.next) items[i++] = node.value;
        return items;
    }

    private static final class ListNode {
        private final Item value;
        private ListNode next;
        private ListNode prev;

        private ListNode(Item value) { this.value = value; }
    }
}

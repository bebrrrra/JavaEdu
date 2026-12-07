package block7.lab29;

public class RestaurantOrder implements Order {
    private Item[] items = new Item[8];
    private int size;

    public boolean add(Item item) {
        if (item == null) throw new IllegalArgumentException("Позиция не задана");
        if (size == items.length) {
            Item[] expanded = new Item[size * 2];
            System.arraycopy(items, 0, expanded, 0, size);
            items = expanded;
        }
        items[size++] = item;
        return true;
    }

    public boolean remove(String name) { return removeMatching(name, null, false) != 0; }
    public int removeAll(String name) { return removeMatching(name, null, true); }

    protected final int removeMatching(String name, Item item, boolean all) {
        int kept = 0;
        int removed = 0;
        for (int i = 0; i < size; i++) {
            Item current = items[i];
            boolean matches = item != null ? item.equals(current) : current.getName().equals(name);
            if (matches && (all || removed == 0)) removed++;
            else items[kept++] = current;
        }
        for (int i = kept; i < size; i++) items[i] = null;
        size = kept;
        return removed;
    }

    public int itemsQuantity() { return size; }

    public Item[] getItems() {
        Item[] result = new Item[size];
        System.arraycopy(items, 0, result, 0, size);
        return result;
    }
}

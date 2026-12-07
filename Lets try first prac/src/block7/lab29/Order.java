package block7.lab29;

public interface Order {
    boolean add(Item item);
    boolean remove(String name);
    int removeAll(String name);
    int itemsQuantity();
    Item[] getItems();

    default int costTotal() {
        int total = 0;
        for (Item item : getItems()) total += item.getCost();
        return total;
    }

    default int itemQuantity(String name) {
        int count = 0;
        for (Item item : getItems()) {
            if (item.getName().equals(name)) count++;
        }
        return count;
    }

    default String[] itemsNames() {
        Item[] items = getItems();
        String[] names = new String[items.length];
        int size = 0;
        for (Item item : items) {
            String name = item.getName();
            int i = 0;
            while (i < size && !names[i].equals(name)) i++;
            if (i == size) names[size++] = name;
        }
        String[] result = new String[size];
        System.arraycopy(names, 0, result, 0, size);
        return result;
    }

    default Item[] sortedItemsByCostDesc() {
        Item[] items = getItems();
        for (int i = 1; i < items.length; i++) {
            Item item = items[i];
            int j = i;
            while (j > 0 && items[j - 1].getCost() < item.getCost()) {
                items[j] = items[j - 1];
                j--;
            }
            items[j] = item;
        }
        return items;
    }
}

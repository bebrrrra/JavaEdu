package block7.lab30;

public interface Order extends block7.lab29.Order {
    boolean add(MenuItem item);
    boolean remove(MenuItem item);
    int removeAll(MenuItem item);
    MenuItem[] getItems();
    MenuItem[] sortedItemsByCostDesc();
    Customer getCustomer();
    void setCustomer(Customer customer);

    default int itemQuantity(MenuItem item) {
        int count = 0;
        for (MenuItem current : getItems()) {
            if (current.equals(item)) count++;
        }
        return count;
    }
}

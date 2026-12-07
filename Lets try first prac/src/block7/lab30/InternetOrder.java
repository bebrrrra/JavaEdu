package block7.lab30;

import block7.lab29.Item;

public final class InternetOrder extends block7.lab29.InternetOrder implements Order {
    private Customer customer = Customer.MATURE_UNKNOWN_CUSTOMER;

    public boolean add(MenuItem item) { return add((Item) item); }

    @Override
    public boolean add(Item item) {
        if (!(item instanceof MenuItem)) throw new IllegalArgumentException("Требуется позиция меню");
        return super.add(item);
    }

    public boolean remove(MenuItem item) { return removeMatching(null, item, false) != 0; }
    public int removeAll(MenuItem item) { return removeMatching(null, item, true); }

    @Override
    public MenuItem[] getItems() {
        Item[] items = super.getItems();
        MenuItem[] result = new MenuItem[items.length];
        System.arraycopy(items, 0, result, 0, items.length);
        return result;
    }

    @Override
    public MenuItem[] sortedItemsByCostDesc() { return (MenuItem[]) super.sortedItemsByCostDesc(); }

    public Customer getCustomer() { return customer; }

    public void setCustomer(Customer customer) {
        if (customer == null) throw new IllegalArgumentException("Клиент не задан");
        this.customer = customer;
    }
}

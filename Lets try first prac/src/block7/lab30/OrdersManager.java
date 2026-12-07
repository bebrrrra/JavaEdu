package block7.lab30;

public interface OrdersManager {
    Order[] getOrders();

    default int itemsQuantity(String name) {
        int count = 0;
        for (Order order : getOrders()) count += order.itemQuantity(name);
        return count;
    }

    default int itemsQuantity(MenuItem item) {
        int count = 0;
        for (Order order : getOrders()) count += order.itemQuantity(item);
        return count;
    }

    default int ordersCostSummary() {
        int cost = 0;
        for (Order order : getOrders()) cost += order.costTotal();
        return cost;
    }

    default int ordersQuantity() { return getOrders().length; }
}

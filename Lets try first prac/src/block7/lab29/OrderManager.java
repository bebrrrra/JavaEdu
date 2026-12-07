package block7.lab29;

import java.util.HashMap;

public class OrderManager {
    private final Order[] tables;
    private final HashMap<String, Order> deliveries = new HashMap<>();

    public OrderManager(int tableCount) {
        if (tableCount < 1) throw new IllegalArgumentException("Нужно хотя бы одно место");
        tables = new Order[tableCount];
    }

    public void add(int tableNumber, Order order) throws OrderAlreadyAddedException {
        int index = tableIndex(tableNumber);
        if (tables[index] != null) throw new OrderAlreadyAddedException("столик " + tableNumber);
        tables[index] = requireOrder(order);
    }

    public void add(String address, Order order) throws OrderAlreadyAddedException {
        if (address == null || address.isBlank()) throw new IllegalArgumentException("Укажите адрес");
        if (deliveries.containsKey(address)) throw new OrderAlreadyAddedException(address);
        deliveries.put(address, requireOrder(order));
    }

    public Order getOrder(int tableNumber) { return tables[tableIndex(tableNumber)]; }
    public Order getOrder(String address) { return deliveries.get(address); }

    public Order removeOrder(int tableNumber) {
        int index = tableIndex(tableNumber);
        Order order = tables[index];
        tables[index] = null;
        return order;
    }

    public Order removeOrder(String address) { return deliveries.remove(address); }
    public boolean addItem(int tableNumber, Item item) { return requireOrder(getOrder(tableNumber)).add(item); }
    public boolean addItem(String address, Item item) { return requireOrder(getOrder(address)).add(item); }

    public Order[] internetOrders() { return deliveries.values().toArray(new Order[0]); }

    public int internetOrdersCostTotal() {
        int total = 0;
        for (Order order : deliveries.values()) total += order.costTotal();
        return total;
    }

    public int internetItemsQuantity(String name) {
        int count = 0;
        for (Order order : deliveries.values()) count += order.itemQuantity(name);
        return count;
    }

    private int tableIndex(int tableNumber) {
        if (tableNumber < 1 || tableNumber > tables.length) throw new IllegalTableNumber(tableNumber);
        return tableNumber - 1;
    }

    private static Order requireOrder(Order order) {
        if (order == null) throw new IllegalArgumentException("Заказ не задан");
        return order;
    }
}

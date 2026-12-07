package block7.lab30;

import block7.lab29.IllegalTableNumber;
import block7.lab29.OrderAlreadyAddedException;

public class TableOrdersManager implements OrdersManager {
    private final Order[] orders;

    public TableOrdersManager(int tableCount) {
        if (tableCount < 1) throw new IllegalArgumentException("Нужно хотя бы одно место");
        orders = new Order[tableCount];
    }

    public void add(Order order, int tableNumber) throws OrderAlreadyAddedException {
        int index = index(tableNumber);
        if (orders[index] != null) throw new OrderAlreadyAddedException("столик " + tableNumber);
        if (order == null) throw new IllegalArgumentException("Заказ не задан");
        orders[index] = order;
    }

    public void addItem(MenuItem item, int tableNumber) {
        Order order = getOrder(tableNumber);
        if (order == null) throw new IllegalArgumentException("Столик свободен");
        order.add(item);
    }

    public int freeTableNumber() {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) return i + 1;
        }
        return 0;
    }

    public int[] freeTableNumbers() {
        int[] result = new int[orders.length - ordersQuantity()];
        int next = 0;
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) result[next++] = i + 1;
        }
        return result;
    }

    public int tableCount() { return orders.length; }
    public Order getOrder(int tableNumber) { return orders[index(tableNumber)]; }

    public void remove(int tableNumber) { orders[index(tableNumber)] = null; }

    public int remove(Order order) {
        for (int i = 0; i < orders.length; i++) {
            if (order != null && orders[i] == order) {
                orders[i] = null;
                return i + 1;
            }
        }
        return 0;
    }

    public int removeAll(Order order) {
        int count = 0;
        while (remove(order) != 0) count++;
        return count;
    }

    public Order[] getOrders() {
        Order[] active = new Order[ordersQuantity()];
        int next = 0;
        for (Order order : orders) {
            if (order != null) active[next++] = order;
        }
        return active;
    }

    @Override
    public int ordersQuantity() {
        int count = 0;
        for (Order order : orders) {
            if (order != null) count++;
        }
        return count;
    }

    private int index(int tableNumber) {
        if (tableNumber < 1 || tableNumber > orders.length) throw new IllegalTableNumber(tableNumber);
        return tableNumber - 1;
    }
}

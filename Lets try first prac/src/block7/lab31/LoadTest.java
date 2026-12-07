package block7.lab31;

import block7.lab30.Dish;
import block7.lab30.InternetOrder;
import block7.lab30.InternetOrdersManager;
import block7.lab30.MenuItem;

public final class LoadTest {
    private static final int ORDERS = 100_000;
    private static final int ITEMS_PER_ORDER = 8;
    private static final MenuItem ITEM = new Dish(120, "Суп", "Овощной суп");

    public static void main(String[] args) {
        run(10_000);
        for (int i = 1; i <= 5; i++) {
            Timing timing = run(ORDERS);
            double total = timing.fill + timing.count + timing.drain;
            System.out.printf(java.util.Locale.ROOT,
                    "%d: %,d orders, %,d items, %.2f ms (fill %.2f, count %.2f, drain %.2f), %,.0f orders/s%n",
                    i, ORDERS, ORDERS * ITEMS_PER_ORDER, total, timing.fill, timing.count,
                    timing.drain, ORDERS * 1000 / total);
        }
    }

    private static Timing run(int size) {
        long start = System.nanoTime();
        InternetOrdersManager manager = new InternetOrdersManager();
        for (int i = 0; i < size; i++) {
            InternetOrder order = new InternetOrder();
            for (int j = 0; j < ITEMS_PER_ORDER; j++) order.add(ITEM);
            manager.add(order);
        }

        long filled = System.nanoTime();
        int items = manager.itemsQuantity(ITEM);
        long counted = System.nanoTime();
        int cost = 0;
        while (manager.order() != null) cost += manager.remove().costTotal();
        long drained = System.nanoTime();

        if (items != size * ITEMS_PER_ORDER || cost != items * ITEM.getCost()
                || manager.ordersQuantity() != 0) {
            throw new IllegalStateException("Неверный результат нагрузочного прогона");
        }
        return new Timing((filled - start) / 1e6, (counted - filled) / 1e6, (drained - counted) / 1e6);
    }

    private record Timing(double fill, double count, double drain) {}
}

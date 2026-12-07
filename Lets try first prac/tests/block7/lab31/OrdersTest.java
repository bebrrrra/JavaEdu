package block7.lab31;

import block7.lab29.IllegalTableNumber;
import block7.lab29.OrderAlreadyAddedException;
import block7.lab29.OrderManager;
import block7.lab29.RestaurantOrder;
import block7.lab30.Address;
import block7.lab30.Customer;
import block7.lab30.Dish;
import block7.lab30.Drink;
import block7.lab30.DrinkTypeEnum;
import block7.lab30.InternetOrder;
import block7.lab30.InternetOrdersManager;
import block7.lab30.Order;
import block7.lab30.TableOrder;
import block7.lab30.TableOrdersManager;
import block7.lab32.OrderStorage;
import org.junit.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.Assert.*;

public class OrdersTest {
    private final Dish pasta = new Dish(320, "Паста", "С томатами");
    private final Drink tea = new Drink(100, "Чай", "Чёрный чай", DrinkTypeEnum.BLACK_TEA, 0);

    @Test
    public void totalsSortAndRemovalInBothOrderTypes() {
        for (Order order : new Order[] {new TableOrder(), new InternetOrder()}) {
            order.add(tea);
            order.add(pasta);
            order.add(tea);
            assertEquals(520, order.costTotal());
            assertEquals(2, order.itemQuantity("Чай"));
            assertEquals(2, order.itemQuantity(tea));
            assertArrayEquals(new String[] {"Чай", "Паста"}, order.itemsNames());
            assertArrayEquals(new Object[] {pasta, tea, tea}, order.sortedItemsByCostDesc());
            assertSame(tea, order.getItems()[0]);
            assertTrue(order.remove("Чай"));
            assertEquals(1, order.removeAll(tea));
            assertFalse(order.remove(tea));
            assertEquals(1, order.removeAll("Паста"));
            assertEquals(0, order.itemsQuantity());
            assertTrue(order.add(tea));
            assertSame(tea, order.getItems()[0]);
        }
    }

    @Test
    public void catchesInvalidPositionsAndTableNumbers() {
        assertThrows(IllegalArgumentException.class, () -> new block7.lab29.Drink(-1, "Чай", "Зелёный"));
        assertThrows(IllegalArgumentException.class, () -> new Dish(0, "", "Описание"));
        assertThrows(IllegalArgumentException.class, () -> new Dish(0, "Паста", " "));
        assertThrows(IllegalArgumentException.class,
                () -> new Drink(50, "Чай", "Чёрный", DrinkTypeEnum.BLACK_TEA, Double.NaN));
        assertThrows(IllegalTableNumber.class, () -> new TableOrdersManager(2).getOrder(0));
        assertThrows(IllegalTableNumber.class, () -> new OrderManager(2).removeOrder(3));
    }

    @Test
    public void catchesDuplicateTableAndDelivery() throws OrderAlreadyAddedException {
        OrderManager manager = new OrderManager(2);
        manager.add(1, new RestaurantOrder());
        manager.addItem(1, pasta);
        assertThrows(OrderAlreadyAddedException.class, () -> manager.add(1, new RestaurantOrder()));
        manager.add("адрес", new block7.lab29.InternetOrder(new block7.lab29.Item[] {tea}));
        assertThrows(OrderAlreadyAddedException.class, () -> manager.add("адрес", new RestaurantOrder()));
        assertEquals(1, manager.internetOrders().length);
        assertEquals(100, manager.internetOrdersCostTotal());
        assertEquals(1, manager.internetItemsQuantity("Чай"));
        assertNotNull(manager.removeOrder("адрес"));
        assertNull(manager.getOrder("адрес"));
        assertEquals(320, manager.removeOrder(1).costTotal());
    }

    @Test
    public void tableNumbersAndDeliveryQueue() throws OrderAlreadyAddedException {
        TableOrdersManager tables = new TableOrdersManager(3);
        Order first = new TableOrder();
        tables.add(first, 2);
        tables.addItem(pasta, 2);
        assertEquals(320, tables.ordersCostSummary());
        assertArrayEquals(new int[] {1, 3}, tables.freeTableNumbers());
        assertEquals(1, tables.freeTableNumber());
        assertThrows(OrderAlreadyAddedException.class, () -> tables.add(new TableOrder(), 2));
        assertEquals(2, tables.remove(first));

        InternetOrdersManager queue = new InternetOrdersManager();
        Order second = new InternetOrder();
        second.add(tea);
        queue.add(first);
        queue.add(second);
        assertEquals(1, queue.itemsQuantity(tea));
        assertEquals(1, queue.itemsQuantity("Чай"));
        assertSame(first, queue.order());
        assertSame(first, queue.remove());
        assertSame(second, queue.remove());
        assertNull(queue.remove());
        assertTrue(queue.add(second));
        assertArrayEquals(new Order[] {second}, queue.getOrders());
    }

    @Test
    public void savesAndRestoresTablesCustomersAndQueueOrder() throws Exception {
        Path file = Files.createTempFile("block7-orders-", ".dat");
        try {
            TableOrdersManager tables = new TableOrdersManager(4);
            Order table = new TableOrder();
            table.add(pasta);
            tables.add(table, 3);
            InternetOrdersManager deliveries = new InternetOrdersManager();
            Order delivery = new InternetOrder();
            Customer customer = new Customer("Анна", "Иванова", 20,
                    new Address("Москва", 123456, "Садовая", 7, 'А', 42));
            delivery.setCustomer(customer);
            delivery.add(tea);
            deliveries.add(delivery);
            Order next = new InternetOrder();
            next.add(pasta);
            deliveries.add(next);

            OrderStorage.save(file, new OrderStorage.State(tables, deliveries));
            OrderStorage.State loaded = OrderStorage.load(file);
            assertArrayEquals(new int[] {1, 2, 4}, loaded.tables().freeTableNumbers());
            assertEquals(320, loaded.tables().getOrder(3).costTotal());
            Order loadedDelivery = loaded.deliveries().remove();
            assertEquals(customer, loadedDelivery.getCustomer());
            Drink loadedTea = (Drink) loadedDelivery.getItems()[0];
            assertEquals(DrinkTypeEnum.BLACK_TEA, loadedTea.getType());
            assertFalse(loadedTea.isAlcoholicDrink());
            assertEquals(100, loadedTea.getCost());
            assertEquals(320, loaded.deliveries().order().costTotal());
            Files.writeString(file, "bad file");
            assertThrows(IOException.class, () -> OrderStorage.load(file));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}

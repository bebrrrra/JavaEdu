package block7.lab32;

import block7.lab29.OrderAlreadyAddedException;
import block7.lab30.Customer;
import block7.lab30.InternetOrder;
import block7.lab30.InternetOrdersManager;
import block7.lab30.MenuItem;
import block7.lab30.Order;
import block7.lab30.TableOrder;
import block7.lab30.TableOrdersManager;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class OrderStorage {
    private OrderStorage() {}

    public record State(TableOrdersManager tables, InternetOrdersManager deliveries) {}

    public static void save(Path path, State state) throws IOException {
        SavedOrder[] tables = new SavedOrder[state.tables.tableCount()];
        for (int i = 0; i < tables.length; i++) {
            Order order = state.tables.getOrder(i + 1);
            if (order != null) tables[i] = SavedOrder.from(order);
        }
        Order[] activeDeliveries = state.deliveries.getOrders();
        SavedOrder[] deliveries = new SavedOrder[activeDeliveries.length];
        for (int i = 0; i < deliveries.length; i++) deliveries[i] = SavedOrder.from(activeDeliveries[i]);

        Path destination = path.toAbsolutePath();
        Path temporary = Files.createTempFile(destination.getParent(), "orders-", ".tmp");
        try {
            try (ObjectOutputStream stream = new ObjectOutputStream(Files.newOutputStream(temporary))) {
                stream.writeObject(new Snapshot(tables, deliveries));
            }
            Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    public static State load(Path path) throws IOException {
        try (ObjectInputStream stream = new ObjectInputStream(Files.newInputStream(path))) {
            stream.setObjectInputFilter(ObjectInputFilter.Config.createFilter(
                    "maxdepth=16;maxarray=1000000;block7.lab32.OrderStorage$Snapshot;"
                    + "block7.lab32.OrderStorage$SavedOrder;block7.lab30.MenuItem;block7.lab30.Drink;"
                    + "block7.lab30.Dish;block7.lab30.Customer;block7.lab30.Address;"
                    + "block7.lab30.DrinkTypeEnum;block7.lab29.Position;java.lang.Enum;!*"));
            if (!(stream.readObject() instanceof Snapshot snapshot)) {
                throw new InvalidObjectException("Файл не содержит заказы");
            }

            TableOrdersManager tables = new TableOrdersManager(snapshot.tables.length);
            for (int i = 0; i < snapshot.tables.length; i++) {
                SavedOrder saved = snapshot.tables[i];
                if (saved != null) tables.add(saved.restore(new TableOrder()), i + 1);
            }
            InternetOrdersManager deliveries = new InternetOrdersManager();
            for (SavedOrder saved : snapshot.deliveries) deliveries.add(saved.restore(new InternetOrder()));
            return new State(tables, deliveries);
        } catch (ClassNotFoundException | OrderAlreadyAddedException | RuntimeException e) {
            throw new IOException("Не удалось восстановить заказы", e);
        }
    }

    private record Snapshot(SavedOrder[] tables, SavedOrder[] deliveries) implements Serializable {
        private static final long serialVersionUID = 1L;
    }

    private record SavedOrder(Customer customer, MenuItem[] items) implements Serializable {
        private static final long serialVersionUID = 1L;

        private static SavedOrder from(Order order) {
            return new SavedOrder(order.getCustomer(), order.getItems());
        }

        private Order restore(Order order) {
            order.setCustomer(customer);
            for (MenuItem item : items) order.add(item);
            return order;
        }
    }
}

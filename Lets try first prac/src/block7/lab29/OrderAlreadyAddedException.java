package block7.lab29;

public class OrderAlreadyAddedException extends Exception {
    public OrderAlreadyAddedException(String key) {
        super("Заказ уже существует: " + key);
    }
}

package block7.lab29;

public class Tester {
    public static void main(String[] args) throws OrderAlreadyAddedException {
        OrderManager manager = new OrderManager(5);
        manager.add(1, new RestaurantOrder());
        manager.addItem(1, new Dish(320, "Паста", "Паста с томатами"));

        Drink tea = new Drink(100, "Чай", "Чёрный чай");
        Order delivery = new InternetOrder(new Item[] {tea, tea});
        manager.add("ул. Садовая, 7", delivery);
        System.out.println("Столик №1: " + manager.getOrder(1).costTotal() + " руб.");
        System.out.println("Доставка: " + manager.internetOrdersCostTotal() + " руб.");
        System.out.println("Порций чая: " + manager.internetItemsQuantity("Чай"));
    }
}

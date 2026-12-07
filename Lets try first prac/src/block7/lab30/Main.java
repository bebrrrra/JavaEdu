package block7.lab30;

import block7.lab29.IllegalTableNumber;
import block7.lab29.OrderAlreadyAddedException;
import block7.lab32.OrderStorage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Scanner;

public final class Main {
    private final Scanner input = new Scanner(System.in);
    private OrderStorage.State state = new OrderStorage.State(new TableOrdersManager(5), new InternetOrdersManager());
    private final Path file;

    private Main(Path file) { this.file = file; }

    public static void main(String[] args) { run(null); }
    public static void run(Path file) { new Main(file).menu(); }

    private void menu() {
        while (true) {
            System.out.println("""
                    1 — Открыть заказ за столиком
                    2 — Оформить доставку
                    3 — Добавить позицию за столик
                    4 — Удалить позицию за столиком
                    5 — Показать заказы
                    6 — Закрыть заказ за столиком
                    7 — Выдать первую доставку
                    0 — Выход""");
            if (file != null) System.out.println("8 — Сохранить заказы\n9 — Загрузить заказы");
            try {
                switch (ask("Действие")) {
                    case "0" -> { return; }
                    case "1" -> state.tables().add(new TableOrder(), table());
                    case "2" -> delivery();
                    case "3" -> {
                        int number = table();
                        state.tables().addItem(readItem(), number);
                    }
                    case "4" -> {
                        Order order = state.tables().getOrder(table());
                        if (order == null || !order.remove(ask("Название"))) System.out.println("Позиция не найдена");
                    }
                    case "5" -> show();
                    case "6" -> state.tables().remove(table());
                    case "7" -> System.out.println(state.deliveries().remove() == null
                            ? "Очередь пуста" : "Доставка выдана");
                    case "8" -> {
                        requireFile();
                        OrderStorage.save(file, state);
                        System.out.println("Сохранено в " + file.toAbsolutePath());
                    }
                    case "9" -> {
                        requireFile();
                        state = OrderStorage.load(file);
                        System.out.println("Заказы загружены");
                    }
                    default -> System.out.println("Неизвестная команда");
                }
            } catch (EndOfInput e) {
                return;
            } catch (IllegalTableNumber | IllegalArgumentException | OrderAlreadyAddedException | IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private int table() { return number("Номер столика"); }

    private void delivery() {
        InternetOrder order = new InternetOrder();
        String first = ask("Имя");
        String second = ask("Фамилия");
        int age = number("Возраст");
        String city = ask("Город");
        int zip = number("Индекс");
        String street = ask("Улица");
        int building = number("Дом");
        String letter = ask("Буква дома (можно оставить пустой)");
        int apartment = number("Квартира");
        order.setCustomer(new Customer(first, second, age,
                new Address(city, zip, street, building, letter.isEmpty() ? ' ' : letter.charAt(0), apartment)));
        do {
            order.add(readItem());
        } while (ask("Добавить ещё позицию? (д/н)").equalsIgnoreCase("д"));
        state.deliveries().add(order);
    }

    private MenuItem readItem() {
        String kind = ask("1 — блюдо, 2 — напиток");
        if (!kind.equals("1") && !kind.equals("2")) throw new IllegalArgumentException("Неизвестный вид позиции");
        String name = ask("Название");
        String description = ask("Описание");
        int cost = number("Цена в рублях");
        if (kind.equals("1")) return new Dish(cost, name, description);
        System.out.println(Arrays.toString(DrinkTypeEnum.values()));
        DrinkTypeEnum type = DrinkTypeEnum.valueOf(ask("Вид напитка").toUpperCase(java.util.Locale.ROOT));
        double alcohol = Double.parseDouble(ask("Процент алкоголя").replace(',', '.'));
        return new Drink(cost, name, description, type, alcohol);
    }

    private void show() {
        System.out.println("Свободные столики: " + Arrays.toString(state.tables().freeTableNumbers()));
        for (int i = 1; i <= state.tables().tableCount(); i++) {
            Order order = state.tables().getOrder(i);
            if (order != null) printOrder("Столик " + i, order);
        }
        for (Order order : state.deliveries().getOrders()) {
            Customer customer = order.getCustomer();
            Address address = customer.address();
            printOrder("Доставка для " + customer.firstName() + " " + customer.secondName()
                    + ", " + address.cityName() + ", " + address.streetName() + " "
                    + address.buildingNumber() + address.buildingLetter() + ", кв. " + address.apartmentNumber(), order);
        }
    }

    private static void printOrder(String label, Order order) {
        System.out.println(label + ": " + order.costTotal() + " руб.");
        for (MenuItem item : order.sortedItemsByCostDesc()) System.out.println("  " + item);
    }

    private void requireFile() {
        if (file == null) throw new IllegalArgumentException("Неизвестная команда");
    }

    private int number(String prompt) { return Integer.parseInt(ask(prompt)); }

    private String ask(String prompt) {
        System.out.print(prompt + ": ");
        if (!input.hasNextLine()) throw new EndOfInput();
        return input.nextLine().strip();
    }

    private static final class EndOfInput extends RuntimeException {}
}

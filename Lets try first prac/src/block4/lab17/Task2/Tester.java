package block4.lab17.Task2;

import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Warehouse warehouse = new Warehouse();

        while (true) {
            System.out.println("\n1. Создать пустой склад");
            System.out.println("2. Добавить товар");
            System.out.println("3. Удалить товар");
            System.out.println("4. Показать товары");
            System.out.println("5. Очистить склад");
            System.out.println("6. Проверить на пустоту");
            System.out.println("7. Показать товары с конца");
            System.out.println("0. Выход");

            System.out.print("Выберите действие: ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    warehouse.create();
                    break;

                case 2:
                    Product product = new Product();
                    product.input(scan);
                    warehouse.add(product);
                    break;

                case 3:
                    System.out.print("Номер товара: ");
                    int index = scan.nextInt();
                    warehouse.remove(index);
                    break;

                case 4:
                    warehouse.print();
                    break;

                case 5:
                    warehouse.clear();
                    break;

                case 6:
                    System.out.println(warehouse.isEmpty());
                    break;

                case 7:
                    warehouse.printReverse();
                    break;

                case 0:
                    scan.close();
                    return;

                default:
                    System.out.println("Неверная команда");
            }
        }
    }
}



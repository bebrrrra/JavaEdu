package block4.lab19.Task1;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Введите ФИО: ");
        String name = scan.nextLine();

        System.out.print("Введите ИНН: ");
        String inn = scan.nextLine();

        Customer customer = new Customer(name, inn);

        try {
            customer.checkINN();
            System.out.println("ИНН действителен!");
            System.out.println("Заказ оформлен на " + name);

        } catch (InvalidINNException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        scan.close();
    }
}


package block4.lab17.Task2;

import java.util.Scanner;

public class Product {
    String name;
    float price;
    int count;

    Product next;
    Product prev;

    public Product() {
        this.next = null;
        this.prev = null;
    }

    public void input(Scanner scan) {
        System.out.println("Введите название товара: ");
        this.name = scan.next();

        System.out.println("Введите цену товара: ");
        this.price = scan.nextFloat();

        System.out.println("Введите количество товара: ");
        this.count = scan.nextInt();
    }

    public void print() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Count: " + count);
    }
}

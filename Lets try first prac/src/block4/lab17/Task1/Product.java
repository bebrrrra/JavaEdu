package block4.lab17.Task1;

import java.util.Scanner;

public class Product {
    String name;
    float price;
    int count;

    Product next;

    public Product(){
        this.next = null;
    }

    public void input(Scanner scan){
        System.out.println("Enter product name: ");
        this.name = scan.next();
        System.out.println("Enter product price: ");
        this.price = scan.nextFloat();
        System.out.println("Enter number of product: ");
        this.count = scan.nextInt();
    }

    public void print(){
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Count: " + count);
    }
}

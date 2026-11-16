package block4.lab18;


import java.util.Scanner;

public class Exception2but4 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            String intString = myScanner.next();
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не целое число!");

        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль!");

        } finally {
            System.out.println("Блок finally выполнен!");
        }
    }

    public static void main(String[] args) {
        Exception2but4 obj = new Exception2but4();
        obj.exceptionDemo();
    }
}


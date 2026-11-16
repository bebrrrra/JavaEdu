package block4.lab18;


import java.util.Scanner;

public class Exception2dot0 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            String intString = myScanner.next();
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);

        } catch (Exception e) {
            System.out.println("Общая ошибка!");

        /*} catch (NumberFormatException e) {
            System.out.println("Ошибка ввода!");

        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль!");*/
        }
    }

    public static void main(String[] args) {
        Exception2dot0 obj = new Exception2dot0();
        obj.exceptionDemo();
    }
}


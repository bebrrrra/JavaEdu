package block5.lab22;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите выражение в ОПН (например, 2 3 +):");
            if (scanner.hasNextLine()) {
                try {
                    System.out.println("Результат: " + new RpnCalculator().evaluate(scanner.nextLine()));
                } catch (IllegalArgumentException | ArithmeticException exception) {
                    System.out.println("Ошибка: " + exception.getMessage());
                }
            }
        }
    }
}

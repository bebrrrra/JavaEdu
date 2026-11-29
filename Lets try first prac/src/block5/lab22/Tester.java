package block5.lab22;

import java.util.NoSuchElementException;

public class Tester {
    public static void main(String[] args) {
        RpnCalculator calculator = new RpnCalculator();
        checkEquals(5, calculator.evaluate("2 3 +"));
        checkEquals(26, calculator.evaluate("2 3 * 4 5 * +"));
        checkEquals(-2.0 / 31, calculator.evaluate("2 3 4 5 6 * + - /"));
        checkEquals(-3, calculator.evaluate("2 5 -"));
        checkEquals(2.5, calculator.evaluate("5 2 /"));
        checkEquals(-0.8, calculator.evaluate("  -1.25\t.45\n+  "));
        checkEquals(4, calculator.evaluate("4"));
        checkEquals(25, calculator.evaluate("2e1 5 +"));
        expectError(IllegalArgumentException.class, "Введите выражение", () -> calculator.evaluate(null));
        expectError(IllegalArgumentException.class, "Введите выражение", () -> calculator.evaluate("  "));
        expectError(IllegalArgumentException.class, "Недопустимый элемент", () -> calculator.evaluate("1 x +"));
        expectError(IllegalArgumentException.class, "Недопустимый элемент", () -> calculator.evaluate("NaN"));
        expectError(IllegalArgumentException.class, "Недопустимый элемент", () -> calculator.evaluate("1 2 ^"));
        expectError(IllegalArgumentException.class, "POP", () -> calculator.evaluate("1 2 + *"));
        expectError(IllegalArgumentException.class, "POP", () -> calculator.evaluate("+"));
        expectError(IllegalArgumentException.class, "лишние операнды", () -> calculator.evaluate("1 2"));
        expectError(ArithmeticException.class, "Деление на ноль", () -> calculator.evaluate("1 -0 /"));
        expectError(IllegalArgumentException.class, "диапазона", () -> calculator.evaluate("1e400"));
        expectError(ArithmeticException.class, "диапазона", () -> calculator.evaluate("1e308 10 *"));
        checkEquals(3, calculator.evaluate("1 2 +"));

        expectError(IllegalArgumentException.class, "Ёмкость", () -> new DoubleStack(0));
        expectError(IllegalArgumentException.class, "Ёмкость", () -> new DoubleStack(-1));
        DoubleStack stack = new DoubleStack(2);
        check(stack.isEmpty() && !stack.isFull() && stack.size() == 0, "Новый стек должен быть пуст");
        expectError(NoSuchElementException.class, "POP", stack::pop);
        stack.push(10);
        stack.push(20);
        check(stack.isFull() && stack.size() == 2, "Стек должен быть заполнен");
        expectError(IllegalStateException.class, "заполнен", () -> stack.push(30));
        checkEquals(20, stack.pop());
        checkEquals(10, stack.pop());
        expectError(NoSuchElementException.class, "POP", stack::pop);
        check(stack.isEmpty() && stack.size() == 0, "Стек должен быть пуст после извлечения");
        stack.push(40);
        checkEquals(40, stack.pop());

        System.out.println("Все тесты пройдены.");
    }

    private static void checkEquals(double expected, double actual) {
        check(Double.isFinite(actual) && Math.abs(expected - actual) < 1e-12,
                "Ожидалось " + expected + ", получено " + actual);
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void expectError(Class<? extends RuntimeException> type, String message, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException exception) {
            if (type.isInstance(exception) && exception.getMessage().contains(message)) {
                return;
            }
            throw new AssertionError("Получена неожиданная ошибка", exception);
        }
        throw new AssertionError("Ожидалась ошибка " + type.getSimpleName());
    }
}

package block5.lab22;

public class RpnCalculator {
    public double evaluate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Введите выражение");
        }

        String[] tokens = expression.strip().split("\\p{javaWhitespace}+");
        DoubleStack stack = new DoubleStack(tokens.length);
        for (String token : tokens) {
            switch (token) {
                case "+", "-", "*", "/" -> applyOperator(stack, token);
                default -> stack.push(parseNumber(token));
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("В выражении остались лишние операнды");
        }
        return stack.pop();
    }

    private static double parseNumber(String token) {
        if (!token.matches("[+-]?(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)(?:[eE][+-]?[0-9]+)?")) {
            throw new IllegalArgumentException("Недопустимый элемент: " + token);
        }
        double value = Double.parseDouble(token);
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Число вне допустимого диапазона: " + token);
        }
        return value;
    }

    private static void applyOperator(DoubleStack stack, String operator) {
        if (stack.size() < 2) {
            throw new IllegalArgumentException("Невозможно выполнить POP для пустого стека: "
                    + "операции " + operator + " нужны два операнда");
        }
        double right = stack.pop();
        double left = stack.pop();

        if (operator.equals("/") && right == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        double result = switch (operator) {
            case "+" -> left + right;
            case "-" -> left - right;
            case "*" -> left * right;
            case "/" -> left / right;
            default -> throw new IllegalArgumentException("Неизвестная операция: " + operator);
        };
        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Результат вне допустимого диапазона");
        }
        stack.push(result);
    }
}

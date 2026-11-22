package block4.lab20;

class Calculator {
    public static <A extends Number, B extends Number> double sum(A a, B b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static <A extends Number, B extends Number> double multiply(A a, B b) {
        return a.doubleValue() * b.doubleValue();
    }

    public static <A extends Number, B extends Number> double divide(A a, B b) {
        if (b.doubleValue() == 0.0) throw new ArithmeticException("Division by zero");
        return a.doubleValue() / b.doubleValue();
    }

    public static <A extends Number, B extends Number> double subtraction(A a, B b) {
        return a.doubleValue() - b.doubleValue();
    }
}
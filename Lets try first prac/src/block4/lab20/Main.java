package block4.lab20;

import java.io.Serializable;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Tasks 1-3 ===");
        GenericTriple<String, Dog, Integer> triple =
                new GenericTriple<>("Hello", new Dog("Rex"), 25);
        System.out.println(triple.getFirst());
        System.out.println(triple.getSecond());
        System.out.println(triple.getThird());
        triple.printTypes();

        System.out.println("\n=== MinMax ===");
        MinMax<Integer> numbers = new MinMax<>(new Integer[]{5, 2, 9, 1, 7});
        System.out.println("Min: " + numbers.min());
        System.out.println("Max: " + numbers.max());

        System.out.println("\n=== Calculator ===");
        System.out.println("Sum: " + Calculator.sum(10, 2.5));
        System.out.println("Multiply: " + Calculator.multiply(4, 2.5f));
        System.out.println("Divide: " + Calculator.divide(10, 4.0));
        System.out.println("Subtract: " + Calculator.subtraction(10L, 2.5));


    }
}

class GenericTriple<T extends Comparable<? super T>, V extends Animal & Serializable, K> {
    private final T first;
    private final V second;
    private final K third;

    public GenericTriple(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() { return first; }
    public V getSecond() { return second; }
    public K getThird() { return third; }

    public void printTypes() {
        System.out.println("T: " + first.getClass().getName());
        System.out.println("V: " + second.getClass().getName());
        System.out.println("K: " + third.getClass().getName());
    }
}

class Animal {
    private final String name;
    public Animal(String name) { this.name = name; }
    @Override
    public String toString() { return name; }
}

class Dog extends Animal implements Serializable {
    private static final long serialVersionUID = 1L;
    public Dog(String name) { super(name); }
}

class MinMax<T extends Comparable<? super T>> {
    private final T[] array;

    public MinMax(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        for (T element : array) {
            if (element == null) {
                throw new IllegalArgumentException("Array must not contain null");
            }
        }
        this.array = array.clone();
    }

    public T min() {
        T result = array[0];
        for (T element : array) {
            if (element.compareTo(result) < 0) result = element;
        }
        return result;
    }

    public T max() {
        T result = array[0];
        for (T element : array) {
            if (element.compareTo(result) > 0) result = element;
        }
        return result;
    }
}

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

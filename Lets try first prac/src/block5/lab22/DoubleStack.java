package block5.lab22;

import java.util.NoSuchElementException;

public class DoubleStack {
    private final double[] elements;
    private int size;

    public DoubleStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость стека должна быть положительной");
        }
        elements = new double[capacity];
    }

    public void push(double value) {
        if (isFull()) {
            throw new IllegalStateException("Стек заполнен");
        }
        elements[size++] = value;
    }

    public double pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Невозможно выполнить POP для пустого стека");
        }
        return elements[--size];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == elements.length;
    }
}

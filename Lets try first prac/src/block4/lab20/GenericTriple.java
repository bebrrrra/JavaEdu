package block4.lab20;

import java.io.Serializable;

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

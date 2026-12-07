package block6.lab28;

import java.util.HashSet;
import java.util.TreeSet;

public class Task1 {
    public static <T extends Comparable<? super T>> TreeSet<T> toTreeSet(HashSet<T> set) {
        return new TreeSet<>(set);
    }

    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("груша");
        set.add("яблоко");
        set.add("банан");
        set.add("яблоко");

        System.out.println("HashSet: " + set);
        System.out.println("TreeSet: " + toTreeSet(set));
    }
}

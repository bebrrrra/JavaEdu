package block6.lab27;

import java.util.PriorityQueue;
import java.util.Set;

public class Task4 {
    public static void main(String[] args) {
        Set<Integer> values = Set.of(42, 17, 91, 8, 63, 24, 55, 3, 37, 12);
        PriorityQueue<Integer> queue = new PriorityQueue<>(values);

        System.out.println("Размер очереди: " + queue.size());
        for (int i = 0; i < 4; i++) {
            System.out.println("Извлечено: " + queue.poll());
        }
        System.out.println("Осталось элементов: " + queue.size());
    }
}

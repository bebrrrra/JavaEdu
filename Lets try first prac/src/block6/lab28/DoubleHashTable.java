package block6.lab28;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

public class DoubleHashTable<V> {
    private final List<LinkedList<Entry<V>>> buckets;
    private int size;

    public DoubleHashTable(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость должна быть положительной");
        }

        buckets = new ArrayList<>(capacity);
        for (int i = 0; i < capacity; i++) {
            buckets.add(new LinkedList<>());
        }
    }

    public V put(double key, V value) {
        Objects.requireNonNull(value);
        long bits = keyBits(key);
        LinkedList<Entry<V>> bucket = bucketFor(bits);
        for (Entry<V> entry : bucket) {
            if (entry.key == bits) {
                V previous = entry.value;
                entry.value = value;
                return previous;
            }
        }

        bucket.add(new Entry<>(bits, value));
        size++;
        return null;
    }

    public V get(double key) {
        long bits = keyBits(key);
        for (Entry<V> entry : bucketFor(bits)) {
            if (entry.key == bits) {
                return entry.value;
            }
        }
        return null;
    }

    public V remove(double key) {
        long bits = keyBits(key);
        var iterator = bucketFor(bits).iterator();
        while (iterator.hasNext()) {
            Entry<V> entry = iterator.next();
            if (entry.key == bits) {
                iterator.remove();
                size--;
                return entry.value;
            }
        }
        return null;
    }

    public int size() {
        return size;
    }

    private static long keyBits(double key) {
        // Оба представления нуля соответствуют одному ключу.
        return key == 0.0 ? 0L : Double.doubleToLongBits(key);
    }

    private LinkedList<Entry<V>> bucketFor(long bits) {
        // Объединяем старшие и младшие биты double. Коллизии хранятся в цепочке.
        int hash = Long.hashCode(bits);
        int index = Math.floorMod(hash, buckets.size());
        return buckets.get(index);
    }

    private static class Entry<V> {
        private final long key;
        private V value;

        private Entry(long key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}

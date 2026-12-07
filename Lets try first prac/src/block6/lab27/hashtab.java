package block6.lab27;

import java.util.Objects;

public final class hashtab {
    private Entry[] buckets;

    public hashtab() {
        hashtabInit();
    }

    public void hashtabInit() {
        buckets = new Entry[16];
    }

    public int hashtabHash(String key) {
        return Math.floorMod(Objects.requireNonNull(key, "Ключ").hashCode(), buckets.length);
    }

    public void hashtabAdd(String key, String value) {
        int index = hashtabHash(key);
        Objects.requireNonNull(value, "Значение");
        Entry entry = find(key, index);
        if (entry == null) {
            buckets[index] = new Entry(key, value, buckets[index]);
        } else {
            entry.value = value;
        }
    }

    public String hashtabLookup(String key) {
        Entry entry = find(key, hashtabHash(key));
        return entry == null ? null : entry.value;
    }

    public boolean hashtabDelete(String key) {
        int index = hashtabHash(key);
        Entry previous = null;
        for (Entry entry = buckets[index]; entry != null; entry = entry.next) {
            if (entry.key.equals(key)) {
                if (previous == null) {
                    buckets[index] = entry.next;
                } else {
                    previous.next = entry.next;
                }
                return true;
            }
            previous = entry;
        }
        return false;
    }

    private Entry find(String key, int index) {
        for (Entry entry = buckets[index]; entry != null; entry = entry.next) {
            if (entry.key.equals(key)) {
                return entry;
            }
        }
        return null;
    }

    private static final class Entry {
        private final String key;
        private String value;
        private Entry next;

        private Entry(String key, String value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}

package block6.lab27;

public class Task2 {
    private static final String[] KEYS = {
            "Aa", "BB", "Java", "Python", "Kotlin", "Scala", "Ruby", "Go", "Rust", "Swift"
    };

    public static hashtab createDictionary() {
        hashtab dictionary = new hashtab();
        for (int i = 0; i < KEYS.length; i++) {
            dictionary.hashtabAdd(KEYS[i], "Значение " + (i + 1));
        }
        return dictionary;
    }

    public static void main(String[] args) {
        hashtab dictionary = createDictionary();
        for (int i = 0; i < KEYS.length; i++) {
            String value = dictionary.hashtabLookup(KEYS[i]);
            if (!("Значение " + (i + 1)).equals(value)) {
                throw new IllegalStateException("Неверное значение для ключа " + KEYS[i]);
            }
            System.out.println(KEYS[i] + " → " + value);
        }
    }
}

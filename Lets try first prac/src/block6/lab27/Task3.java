package block6.lab27;

public class Task3 {
    public static void main(String[] args) {
        hashtab dictionary = Task2.createDictionary();
        System.out.println("Поиск Aa: " + dictionary.hashtabLookup("Aa"));
        System.out.println("Корзина Aa и BB: " + dictionary.hashtabHash("Aa"));
        boolean removed = dictionary.hashtabDelete("Aa");
        String otherValue = dictionary.hashtabLookup("BB");
        if (!removed || dictionary.hashtabLookup("Aa") != null || !"Значение 2".equals(otherValue)) {
            throw new IllegalStateException("Ошибка удаления при коллизии");
        }
        System.out.println("Ключ Aa удалён: " + removed);
        System.out.println("Поиск Aa после удаления: элемент отсутствует");
        System.out.println("Поиск BB после удаления Aa: " + otherValue);
    }
}

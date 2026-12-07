package block6.lab28;

public class Task3 {
    public static void main(String[] args) {
        DoubleHashTable<String> table = new DoubleHashTable<>(8);
        table.put(1.5, "первое значение");
        table.put(-2.75, "второе значение");

        System.out.println("Ключ 1.5: " + table.get(1.5));
        System.out.println("Ключ -2.75: " + table.get(-2.75));
        System.out.println("Старое значение по ключу 1.5: " + table.put(1.5, "новое значение"));
        System.out.println("Удалено: " + table.remove(-2.75));
        System.out.println("Размер таблицы: " + table.size());
    }
}

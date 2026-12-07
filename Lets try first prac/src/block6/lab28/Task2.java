package block6.lab28;

import java.util.HashMap;
import java.util.Map;

public class Task2 {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> people = new HashMap<>();
        people.put("Иванов", "Алексей");
        people.put("Петров", "Мария");
        people.put("Сидоров", "Иван");
        people.put("Смирнов", "Алексей");
        people.put("Волков", "Анна");
        people.put("Орлов", "Дмитрий");
        people.put("Козлов", "Мария");
        people.put("Попов", "Елена");
        people.put("Соколов", "Павел");
        people.put("Морозов", "Алексей");
        return people;
    }

    public static int getSameFirstNameCount(Map<String, String> people, String name) {
        int count = 0;
        for (String firstName : people.values()) {
            if (firstName.equals(name)) {
                count++;
            }
        }
        return count;
    }

    public static int getSameLastNameCount(Map<String, String> people, String lastName) {
        // Фамилия служит ключом HashMap, поэтому по ней хранится максимум одна запись.
        return people.containsKey(lastName) ? 1 : 0;
    }
}

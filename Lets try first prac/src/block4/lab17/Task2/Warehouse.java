
package block4.lab17.Task2;

public class Warehouse {
    Product head;
    Product tail;

    public Warehouse() {
        head = null;
        tail = null;
    }

    // Создание пустого списка
    public void create() {
        head = null;
        tail = null;
    }

    // Добавление товара в конец
    public void add(Product product) {
        product.next = null;

        if (isEmpty()) {
            head = product;
            tail = product;
            product.prev = null;
            return;
        }

        tail.next = product;
        product.prev = tail;
        tail = product;
    }

    // Удаление товара по номеру
    public void remove(int index) {
        if (isEmpty() || index < 1) {
            System.out.println("Неверный номер товара");
            return;
        }

        Product current = head;

        for (int i = 1; i < index; i++) {
            if (current == null) {
                System.out.println("Неверный номер товара");
                return;
            }
            current = current.next;
        }

        if (current == null) {
            System.out.println("Неверный номер товара");
            return;
        }

        if (current.prev != null) {
            current.prev.next = current.next;
        } else {
            head = current.next;
        }

        if (current.next != null) {
            current.next.prev = current.prev;
        } else {
            tail = current.prev;
        }

        current.next = null;
        current.prev = null;

        System.out.println("Товар удалён");
    }

    // Вывод списка с начала
    public void print() {
        if (isEmpty()) {
            System.out.println("Склад пуст");
            return;
        }

        Product current = head;
        int i = 1;

        while (current != null) {
            System.out.println("Товар №" + i);
            current.print();
            current = current.next;
            i++;
        }
    }

    // Вывод списка с конца
    public void printReverse() {
        Product current = tail;

        while (current != null) {
            current.print();
            current = current.prev;
        }
    }

    // Очистка списка
    public void clear() {
        head = null;
        tail = null;
    }

    // Проверка на пустоту
    public boolean isEmpty() {
        return head == null;
    }
}

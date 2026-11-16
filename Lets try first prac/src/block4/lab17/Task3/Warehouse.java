package block4.lab17.Task3;

public class Warehouse {
    Product head;
    Product tail;

    public Warehouse() {
        head = null;
        tail = null;
    }

    public void create() {
        head = null;
        tail = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void add(Product product) {
        if (isEmpty()) {
            head = product;
            tail = product;
            product.next = head;
            return;
        }

        tail.next = product;
        tail = product;
        tail.next = head;
    }

    public void remove(int index) {
        if (isEmpty() || index < 1) {
            System.out.println("Неверный номер товара");
            return;
        }

        if (index == 1) {
            if (head == tail) {
                head = null;
                tail = null;
            } else {
                head = head.next;
                tail.next = head;
            }
            return;
        }

        Product current = head;

        for (int i = 1; i < index - 1; i++) {
            if (current == tail) {
                System.out.println("Неверный номер товара");
                return;
            }
            current = current.next;
        }

        if (current == tail || current.next == head) {
            System.out.println("Неверный номер товара");
            return;
        }

        Product deleted = current.next;
        current.next = deleted.next;

        if (deleted == tail) {
            tail = current;
        }

        deleted.next = null;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Склад пуст");
            return;
        }

        Product current = head;
        int i = 1;

        do {
            System.out.println("Товар №" + i);
            current.print();

            current = current.next;
            i++;
        } while (current != head);
    }

    public void clear() {
        head = null;
        tail = null;
    }
}


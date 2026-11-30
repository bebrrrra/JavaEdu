package block5.lab23;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class Tester {
    public static void main(String[] args) {
        test(new ArrayQueue<Integer>());
        test(new LinkedQueue<Integer>());

        ArrayQueueADT<Integer> adt = new ArrayQueueADT<>();
        ArrayQueueADT<Integer> other = new ArrayQueueADT<>();
        ArrayQueueADT.enqueue(other, 99);
        test(() -> ArrayQueueADT.clear(adt), value -> ArrayQueueADT.enqueue(adt, value),
                () -> ArrayQueueADT.element(adt), () -> ArrayQueueADT.dequeue(adt),
                () -> ArrayQueueADT.size(adt), () -> ArrayQueueADT.isEmpty(adt));
        check(1, ArrayQueueADT.size(other));
        check(99, ArrayQueueADT.dequeue(other));

        test(ArrayQueueModule::clear, ArrayQueueModule::enqueue,
                ArrayQueueModule::element, ArrayQueueModule::dequeue,
                ArrayQueueModule::size, ArrayQueueModule::isEmpty);

        System.out.println("Все четыре реализации очереди прошли тесты.");
    }

    private static void test(Queue<Integer> queue) {
        test(queue::clear, queue::enqueue, queue::element, queue::dequeue, queue::size, queue::isEmpty);
    }

    private static void test(Runnable clear, Consumer<Integer> enqueue, Supplier<?> element,
                             Supplier<?> dequeue, IntSupplier size, BooleanSupplier isEmpty) {
        clear.run();
        check(true, isEmpty.getAsBoolean());
        expectError(NoSuchElementException.class, element::get);
        expectError(NoSuchElementException.class, dequeue::get);
        expectError(NullPointerException.class, () -> enqueue.accept(null));
        check(0, size.getAsInt());

        for (int i = 0; i < 8; i++) {
            enqueue.accept(i);
        }
        for (int i = 0; i < 3; i++) {
            check(i, dequeue.get());
        }
        // Сначала хвост проходит через конец массива, затем массив расширяется.
        for (int i = 8; i < 40; i++) {
            enqueue.accept(i);
        }
        check(false, isEmpty.getAsBoolean());
        check(37, size.getAsInt());
        check(3, element.get());
        check(37, size.getAsInt());
        for (int i = 3; i < 40; i++) {
            check(i, dequeue.get());
        }
        check(0, size.getAsInt());
        check(true, isEmpty.getAsBoolean());

        enqueue.accept(7);
        enqueue.accept(7);
        clear.run();
        check(0, size.getAsInt());
        expectError(NoSuchElementException.class, dequeue::get);
        enqueue.accept(42);
        check(42, dequeue.get());
        check(true, isEmpty.getAsBoolean());
    }

    private static void check(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("Ожидалось " + expected + ", получено " + actual);
        }
    }

    private static void expectError(Class<? extends RuntimeException> type, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException exception) {
            if (type.isInstance(exception)) {
                return;
            }
            throw new AssertionError("Получено неожиданное исключение", exception);
        }
        throw new AssertionError("Ожидалось исключение " + type.getSimpleName());
    }
}

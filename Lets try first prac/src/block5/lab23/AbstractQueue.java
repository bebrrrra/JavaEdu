package block5.lab23;

import java.util.NoSuchElementException;
import java.util.Objects;

/** Общие проверки и учёт размера. Размер изменяется после изменения хранилища. */
public abstract class AbstractQueue<T> implements Queue<T> {
    private int size;

    @Override
    public final void enqueue(T element) {
        Objects.requireNonNull(element, "Элемент очереди не может быть null");
        addLast(element);
        size++;
    }

    @Override
    public final T element() {
        requireNotEmpty();
        return first();
    }

    @Override
    public final T dequeue() {
        T result = element();
        removeFirst();
        size--;
        return result;
    }

    @Override
    public final int size() {
        return size;
    }

    @Override
    public final boolean isEmpty() {
        return size == 0;
    }

    @Override
    public final void clear() {
        clearStorage();
        size = 0;
    }

    private void requireNotEmpty() {
        if (isEmpty()) {
            throw new NoSuchElementException("Очередь пуста");
        }
    }

    protected abstract void addLast(T element);

    protected abstract T first();

    protected abstract void removeFirst();

    protected abstract void clearStorage();
}

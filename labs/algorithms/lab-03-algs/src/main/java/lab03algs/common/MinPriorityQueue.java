package lab03algs.common;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

public final class MinPriorityQueue<T> {

    private static final int DEFAULT_CAPACITY = 16;

    private final Comparator<? super T> comparator;
    private Object[] heap;
    private int size;

    public MinPriorityQueue(Comparator<? super T> comparator) {
        this(comparator, DEFAULT_CAPACITY);
    }

    public MinPriorityQueue(Comparator<? super T> comparator, int initialCapacity) {
        this.comparator = Objects.requireNonNull(comparator, "Компаратор не может быть null");
        GraphValidation.requirePositive(
                initialCapacity,
                "Начальная ёмкость очереди должна быть положительной"
        );
        this.heap = new Object[initialCapacity];
    }

    public void add(T value) {
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, heap.length * 2);
        }
        heap[size] = value;
        siftUp(size);
        size++;
    }

    public T pop() {
        requireNotEmpty();
        T result = elementAt(0);
        size--;
        heap[0] = heap[size];
        heap[size] = null;
        if (size > 0) {
            siftDown(0);
        }
        return result;
    }

    public T peek() {
        requireNotEmpty();
        return elementAt(0);
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (compare(index, parent) >= 0) {
                return;
            }
            swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = index * 2 + 1;
            if (left >= size) {
                return;
            }
            int smallest = left;
            int right = left + 1;
            if (right < size && compare(right, left) < 0) {
                smallest = right;
            }
            if (compare(smallest, index) >= 0) {
                return;
            }
            swap(index, smallest);
            index = smallest;
        }
    }

    private int compare(int first, int second) {
        return comparator.compare(elementAt(first), elementAt(second));
    }

    private void swap(int first, int second) {
        Object temporary = heap[first];
        heap[first] = heap[second];
        heap[second] = temporary;
    }

    private void requireNotEmpty() {
        if (size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
    }

    @SuppressWarnings("unchecked")
    private T elementAt(int index) {
        return (T) heap[index];
    }
}

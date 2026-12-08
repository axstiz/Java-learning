package lab03algs.common;

public final class ArrayQueue<T> {

    private static final int DEFAULT_CAPACITY = 16;

    private Object[] elements;
    private int head;
    private int tail;
    private int size;

    public ArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    public ArrayQueue(int initialCapacity) {
        GraphValidation.requirePositive(
                initialCapacity,
                "Начальная ёмкость очереди должна быть положительной"
        );
        this.elements = new Object[initialCapacity];
    }

    public void add(T value) {
        if (size == elements.length) {
            grow();
        }
        elements[tail] = value;
        tail = (tail + 1) % elements.length;
        size++;
    }

    public T pop() {
        requireNotEmpty();
        T value = elementAt(head);
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return value;
    }

    public T peek() {
        requireNotEmpty();
        return elementAt(head);
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void grow() {
        Object[] larger = new Object[elements.length * 2];
        for (int index = 0; index < size; index++) {
            larger[index] = elements[(head + index) % elements.length];
        }
        elements = larger;
        head = 0;
        tail = size;
    }

    private void requireNotEmpty() {
        if (size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
    }

    @SuppressWarnings("unchecked")
    private T elementAt(int index) {
        return (T) elements[index];
    }
}

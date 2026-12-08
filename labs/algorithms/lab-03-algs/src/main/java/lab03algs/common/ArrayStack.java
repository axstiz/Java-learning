package lab03algs.common;

import java.util.Arrays;

public final class ArrayStack<T> {

    private static final int DEFAULT_CAPACITY = 16;

    private Object[] elements;
    private int size;

    public ArrayStack() {
        this(DEFAULT_CAPACITY);
    }

    public ArrayStack(int initialCapacity) {
        GraphValidation.requirePositive(
                initialCapacity,
                "Начальная ёмкость стека должна быть положительной"
        );
        this.elements = new Object[initialCapacity];
    }

    public void push(T value) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size++] = value;
    }

    public T pop() {
        requireNotEmpty();
        int index = --size;
        T value = elementAt(index);
        elements[index] = null;
        return value;
    }

    public T peek() {
        requireNotEmpty();
        return elementAt(size - 1);
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void requireNotEmpty() {
        if (size == 0) {
            throw new IllegalStateException("Стек пуст");
        }
    }

    @SuppressWarnings("unchecked")
    private T elementAt(int index) {
        return (T) elements[index];
    }
}

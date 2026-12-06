package edu.course.lab06;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

public final class Stack<T> {
    private final List<T> data = new ArrayList<>();

    public void push(T value) {
        data.add(Objects.requireNonNull(value, "null не разрешён"));
    }

    public T pop() {
        if (data.isEmpty()) {
            throw new NoSuchElementException("Стек пуст");
        }
        return data.remove(data.size() - 1);
    }

    public T peek() {
        if (data.isEmpty()) {
            throw new NoSuchElementException("Стек пуст");
        }
        return data.get(data.size() - 1);
    }

    public int size() {
        return data.size();
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }
}
package edu.course.lab06;

import java.util.ArrayList; // Для хранилища
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

public final class Stack<T> {
    private final List<T> storage = new ArrayList<>();

    public void push(T value) {
        Objects.requireNonNull(value, "Нельзя добавить null в стек!");
        storage.add(value);
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Нельзя извлечь элемент из пустого стека!");
        }
        return storage.remove(storage.size() - 1); // -1 т.к списки с 0
    }
    // Читаем вершину
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Стек пуст!");
        }
        return storage.get(storage.size() - 1);
    }

    public int size() {
        return storage.size();
    }

    public boolean isEmpty() {
        return storage.isEmpty();
    }
}
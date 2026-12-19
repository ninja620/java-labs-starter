package edu.course.lab06;

public class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
    // Изменять значение
    public void set(T value) {
        this.value = value;
    }
}
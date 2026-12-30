package com.javalogic.algorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Implementasi struktur data Stack (LIFO - Last In First Out).
 */
public class CustomStack<T> {
    private final List<T> items = new ArrayList<>();

    public void push(T value) {
        items.add(value);
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack kosong! Tidak dapat melakukan pop.");
        }
        return items.remove(items.size() - 1);
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack kosong! Tidak dapat melakukan peek.");
        }
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    public void clear() {
        items.clear();
    }

    public List<T> toListBottomToTop() {
        return List.copyOf(items);
    }

    @Override
    public String toString() {
        return items.toString();
    }
}

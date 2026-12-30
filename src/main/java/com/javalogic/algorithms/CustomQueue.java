package com.javalogic.algorithms;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Implementasi struktur data Queue (FIFO - First In First Out).
 */
public class CustomQueue<T> {
    private final Deque<T> items = new ArrayDeque<>();

    public void enqueue(T value) {
        items.addLast(value);
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue kosong! Tidak dapat melakukan dequeue.");
        }
        return items.removeFirst();
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue kosong! Tidak dapat melakukan peek.");
        }
        return items.getFirst();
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

    public List<T> toList() {
        return List.copyOf(items);
    }

    @Override
    public String toString() {
        return items.toString();
    }
}

package com.javalogic.algorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Implementasi struktur data Singly Linked List sederhana.
 */
public class CustomLinkedList<T> {

    private static class Node<T> {
        final T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private int size;

    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        node.next = head;
        head = node;
        size++;
    }

    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = node;
        } else {
            Node<T> curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = node;
        }
        size++;
    }

    public boolean remove(T value) {
        if (head == null) {
            return false;
        }
        if (Objects.equals(head.data, value)) {
            head = head.next;
            size--;
            return true;
        }
        Node<T> curr = head;
        while (curr.next != null) {
            if (Objects.equals(curr.next.data, value)) {
                curr.next = curr.next.next;
                size--;
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public int indexOf(T value) {
        Node<T> curr = head;
        int idx = 0;
        while (curr != null) {
            if (Objects.equals(curr.data, value)) {
                return idx;
            }
            curr = curr.next;
            idx++;
        }
        return -1;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public List<T> toList() {
        List<T> result = new ArrayList<>(size);
        Node<T> curr = head;
        while (curr != null) {
            result.add(curr.data);
            curr = curr.next;
        }
        return result;
    }

    public String formatChain() {
        if (head == null) {
            return "(kosong) -> null";
        }
        StringBuilder sb = new StringBuilder();
        Node<T> curr = head;
        while (curr != null) {
            sb.append("[").append(curr.data).append("] -> ");
            curr = curr.next;
        }
        sb.append("null");
        return sb.toString();
    }
}

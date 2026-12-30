package com.javalogic;

import com.javalogic.algorithms.CustomLinkedList;
import com.javalogic.algorithms.CustomQueue;
import com.javalogic.algorithms.CustomStack;
import com.javalogic.algorithms.SearchingAlgorithms;
import com.javalogic.algorithms.SortingAlgorithms;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Pengujian otomatis untuk algoritma searching, sorting, Stack, Queue, dan Linked List.
 */
public class AlgorithmsTest {

    public static int runAll() {
        int passed = 0;

        // Linear Search
        int[] data = {42, 17, 8, 99, 23};
        assertEquals(4, SearchingAlgorithms.linearSearch(data, 23), "linearSearch found");
        assertEquals(-1, SearchingAlgorithms.linearSearch(data, 100), "linearSearch not found");
        passed += 2;

        // Binary Search
        int[] unsorted = {50, 10, 40, 20, 30};
        var bsFound = SearchingAlgorithms.binarySearchWithTrace(unsorted, 30);
        assertEquals(2, bsFound.index(), "binarySearch sorted index");
        var bsMissing = SearchingAlgorithms.binarySearchWithTrace(unsorted, 99);
        assertEquals(-1, bsMissing.index(), "binarySearch not found");
        passed += 2;

        // Bubble Sort
        int[] expected = {5, 8, 17, 23, 42, 64, 99};
        int[] bubbleResult = SortingAlgorithms.bubbleSort(new int[]{42, 17, 8, 99, 23, 5, 64});
        assertTrue(Arrays.equals(expected, bubbleResult), "bubbleSort ordering");
        passed++;

        // Selection Sort
        int[] selResult = SortingAlgorithms.selectionSort(new int[]{42, 17, 8, 99, 23, 5, 64});
        assertTrue(Arrays.equals(expected, selResult), "selectionSort ordering");
        passed++;

        // Stack (LIFO)
        CustomStack<String> stack = new CustomStack<>();
        stack.push("A");
        stack.push("B");
        assertEquals("B", stack.peek(), "stack peek");
        assertEquals("B", stack.pop(), "stack pop LIFO");
        assertEquals(1, stack.size(), "stack size after pop");
        stack.pop();
        assertThrows(NoSuchElementException.class, stack::pop, "stack empty pop throws");
        passed += 4;

        // Queue (FIFO)
        CustomQueue<String> queue = new CustomQueue<>();
        queue.enqueue("Q1");
        queue.enqueue("Q2");
        assertEquals("Q1", queue.peek(), "queue peek");
        assertEquals("Q1", queue.dequeue(), "queue dequeue FIFO");
        assertEquals(1, queue.size(), "queue size after dequeue");
        queue.dequeue();
        assertThrows(NoSuchElementException.class, queue::dequeue, "queue empty dequeue throws");
        passed += 4;

        // Linked List
        CustomLinkedList<String> list = new CustomLinkedList<>();
        list.addLast("B");
        list.addFirst("A");
        list.addLast("C");
        assertEquals(0, list.indexOf("A"), "linkedList indexOf A");
        assertEquals(2, list.indexOf("C"), "linkedList indexOf C");
        assertTrue(list.remove("B"), "linkedList remove B");
        assertEquals(2, list.size(), "linkedList size after remove");
        assertEquals(-1, list.indexOf("B"), "linkedList B removed");
        passed += 5;

        return passed;
    }

    static void assertEquals(Object expected, Object actual, String name) {
        if (!expected.equals(actual)) {
            throw new AssertionError(name + " -> expected: " + expected + ", actual: " + actual);
        }
    }

    static void assertTrue(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError(name + " -> expected true");
        }
    }

    static void assertThrows(Class<? extends Throwable> expectedType, Runnable action, String name) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) {
                return;
            }
            throw new AssertionError(name + " -> wrong exception: " + t.getClass());
        }
        throw new AssertionError(name + " -> expected exception " + expectedType.getSimpleName());
    }
}

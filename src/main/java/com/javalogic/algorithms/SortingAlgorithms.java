package com.javalogic.algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Implementasi algoritma pengurutan (Bubble Sort & Selection Sort)
 * lengkap dengan log langkah demi langkah dan statistik swap/perbandingan.
 */
public final class SortingAlgorithms {

    public record SortResult(int[] sortedArray, List<String> steps, int comparisons, int swaps) {
    }

    private SortingAlgorithms() {
    }

    public static int[] bubbleSort(int[] input) {
        return bubbleSortWithTrace(input).sortedArray();
    }

    public static SortResult bubbleSortWithTrace(int[] input) {
        if (input == null) {
            throw new IllegalArgumentException("Array tidak boleh null.");
        }
        int[] arr = Arrays.copyOf(input, input.length);
        List<String> steps = new ArrayList<>();
        steps.add("Awal: " + Arrays.toString(arr));

        int comparisons = 0;
        int swaps = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    swaps++;
                    swapped = true;
                }
            }
            steps.add(String.format("Pass %d: %s%s", i + 1, Arrays.toString(arr),
                    swapped ? "" : " (tidak ada swap, berhenti lebih awal)"));
            if (!swapped) {
                break;
            }
        }
        steps.add(String.format("Selesai! Hasil: %s | Perbandingan: %d | Swap: %d",
                Arrays.toString(arr), comparisons, swaps));
        return new SortResult(arr, steps, comparisons, swaps);
    }

    public static int[] selectionSort(int[] input) {
        return selectionSortWithTrace(input).sortedArray();
    }

    public static SortResult selectionSortWithTrace(int[] input) {
        if (input == null) {
            throw new IllegalArgumentException("Array tidak boleh null.");
        }
        int[] arr = Arrays.copyOf(input, input.length);
        List<String> steps = new ArrayList<>();
        steps.add("Awal: " + Arrays.toString(arr));

        int comparisons = 0;
        int swaps = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                swap(arr, i, minIdx);
                swaps++;
            }
            steps.add(String.format("Pass %d (min=%d di idx %d -> pos %d): %s",
                    i + 1, arr[i], minIdx, i, Arrays.toString(arr)));
        }
        steps.add(String.format("Selesai! Hasil: %s | Perbandingan: %d | Swap: %d",
                Arrays.toString(arr), comparisons, swaps));
        return new SortResult(arr, steps, comparisons, swaps);
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

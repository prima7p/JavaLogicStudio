package com.javalogic.algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Implementasi algoritma pencarian (Linear Search & Binary Search)
 * lengkap dengan log langkah demi langkah untuk pembelajaran.
 */
public final class SearchingAlgorithms {

    public record SearchResult(int index, List<String> steps, int comparisons) {
        public boolean isFound() {
            return index >= 0;
        }
    }

    private SearchingAlgorithms() {
    }

    public static int linearSearch(int[] arr, int target) {
        return linearSearchWithTrace(arr, target).index();
    }

    public static SearchResult linearSearchWithTrace(int[] arr, int target) {
        if (arr == null) {
            throw new IllegalArgumentException("Array tidak boleh null.");
        }
        List<String> steps = new ArrayList<>();
        steps.add("Data: " + Arrays.toString(arr) + " | Target: " + target);
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                steps.add(String.format("Langkah %d: arr[%d] = %d == %d -> DITEMUKAN!", comparisons, i, arr[i], target));
                return new SearchResult(i, steps, comparisons);
            }
            steps.add(String.format("Langkah %d: arr[%d] = %d != %d", comparisons, i, arr[i], target));
        }
        steps.add("Target " + target + " tidak ditemukan di dalam array.");
        return new SearchResult(-1, steps, comparisons);
    }

    public static int binarySearch(int[] sortedArr, int target) {
        return binarySearchWithTrace(sortedArr, target).index();
    }

    public static SearchResult binarySearchWithTrace(int[] inputArr, int target) {
        if (inputArr == null) {
            throw new IllegalArgumentException("Array tidak boleh null.");
        }
        // Salin dan urutkan array agar Binary Search selalu bekerja pada data terurut
        int[] arr = Arrays.copyOf(inputArr, inputArr.length);
        Arrays.sort(arr);

        List<String> steps = new ArrayList<>();
        steps.add("Data terurut: " + Arrays.toString(arr) + " | Target: " + target);
        int low = 0;
        int high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            steps.add(String.format("Langkah %d: low=%d, high=%d, mid=%d (arr[mid]=%d)",
                    comparisons, low, high, mid, arr[mid]));

            if (arr[mid] == target) {
                steps.add("-> DITEMUKAN pada indeks " + mid + " (array terurut)!");
                return new SearchResult(mid, steps, comparisons);
            } else if (arr[mid] < target) {
                steps.add("   arr[mid] < target -> geser low ke " + (mid + 1));
                low = mid + 1;
            } else {
                steps.add("   arr[mid] > target -> geser high ke " + (mid - 1));
                high = mid - 1;
            }
        }
        steps.add("Target " + target + " tidak ditemukan di dalam array.");
        return new SearchResult(-1, steps, comparisons);
    }
}

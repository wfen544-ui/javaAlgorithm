package com.algorithms.sorting;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SortingAlgorithmsTest {

    private int[] unsorted() { return new int[]{5, 3, 8, 1, 9, 2, 7, 4, 6}; }
    private int[] expected() { return new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}; }

    @Test void bubbleSort() {
        int[] arr = unsorted();
        SortingAlgorithms.bubbleSort(arr);
        assertArrayEquals(expected(), arr);
    }

    @Test void selectionSort() {
        int[] arr = unsorted();
        SortingAlgorithms.selectionSort(arr);
        assertArrayEquals(expected(), arr);
    }

    @Test void insertionSort() {
        int[] arr = unsorted();
        SortingAlgorithms.insertionSort(arr);
        assertArrayEquals(expected(), arr);
    }

    @Test void mergeSort() {
        int[] arr = unsorted();
        SortingAlgorithms.mergeSort(arr, 0, arr.length - 1);
        assertArrayEquals(expected(), arr);
    }

    @Test void quickSort() {
        int[] arr = unsorted();
        SortingAlgorithms.quickSort(arr, 0, arr.length - 1);
        assertArrayEquals(expected(), arr);
    }

    @Test void heapSort() {
        int[] arr = unsorted();
        SortingAlgorithms.heapSort(arr);
        assertArrayEquals(expected(), arr);
    }

    @Test void singleElement() {
        int[] arr = {42};
        SortingAlgorithms.bubbleSort(arr);
        assertArrayEquals(new int[]{42}, arr);
    }

    @Test void alreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        SortingAlgorithms.insertionSort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }
}

package com.algorithms.searching;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SearchingAlgorithmsTest {

    private final int[] sorted = {1, 3, 5, 7, 9, 11, 13, 15};
    private final int[] unsorted = {4, 2, 9, 1, 6, 3};

    @Test void linearSearch_found() {
        assertEquals(2, SearchingAlgorithms.linearSearch(unsorted, 9));
    }

    @Test void linearSearch_notFound() {
        assertEquals(-1, SearchingAlgorithms.linearSearch(unsorted, 42));
    }

    @Test void binarySearch_found() {
        assertEquals(3, SearchingAlgorithms.binarySearch(sorted, 7));
    }

    @Test void binarySearch_notFound() {
        assertEquals(-1, SearchingAlgorithms.binarySearch(sorted, 4));
    }

    @Test void binarySearchRecursive_found() {
        assertEquals(5, SearchingAlgorithms.binarySearchRecursive(sorted, 11, 0, sorted.length - 1));
    }

    @Test void jumpSearch_found() {
        assertEquals(4, SearchingAlgorithms.jumpSearch(sorted, 9));
    }

    @Test void interpolationSearch_found() {
        assertEquals(0, SearchingAlgorithms.interpolationSearch(sorted, 1));
        assertEquals(7, SearchingAlgorithms.interpolationSearch(sorted, 15));
    }
}

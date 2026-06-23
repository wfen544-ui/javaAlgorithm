package com.algorithms.searching;

/**
 * Collection of common searching algorithms.
 */
public class SearchingAlgorithms {

    // ── Linear Search ───────────────────────────────────────────────────────
    /** O(n) time. Works on unsorted arrays. Returns index or -1. */
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++)
            if (arr[i] == target) return i;
        return -1;
    }

    // ── Binary Search (iterative) ───────────────────────────────────────────
    /** O(log n) time. Requires sorted array. Returns index or -1. */
    public static int binarySearch(int[] arr, int target) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    // ── Binary Search (recursive) ───────────────────────────────────────────
    public static int binarySearchRecursive(int[] arr, int target, int lo, int hi) {
        if (lo > hi) return -1;
        int mid = lo + (hi - lo) / 2;
        if (arr[mid] == target) return mid;
        return arr[mid] < target
            ? binarySearchRecursive(arr, target, mid + 1, hi)
            : binarySearchRecursive(arr, target, lo, mid - 1);
    }

    // ── Jump Search ─────────────────────────────────────────────────────────
    /** O(√n) time. Requires sorted array. */
    public static int jumpSearch(int[] arr, int target) {
        int n = arr.length;
        int step = (int) Math.sqrt(n);
        int prev = 0;
        while (arr[Math.min(step, n) - 1] < target) {
            prev = step;
            step += (int) Math.sqrt(n);
            if (prev >= n) return -1;
        }
        while (arr[prev] < target) {
            prev++;
            if (prev == Math.min(step, n)) return -1;
        }
        return (arr[prev] == target) ? prev : -1;
    }

    // ── Interpolation Search ────────────────────────────────────────────────
    /** O(log log n) average for uniform distributions. Requires sorted array. */
    public static int interpolationSearch(int[] arr, int target) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi && target >= arr[lo] && target <= arr[hi]) {
            if (lo == hi) return (arr[lo] == target) ? lo : -1;
            int pos = lo + ((target - arr[lo]) * (hi - lo)) / (arr[hi] - arr[lo]);
            if (arr[pos] == target) return pos;
            if (arr[pos] < target) lo = pos + 1;
            else hi = pos - 1;
        }
        return -1;
    }
}

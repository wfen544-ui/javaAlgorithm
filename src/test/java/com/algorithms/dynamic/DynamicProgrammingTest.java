package com.algorithms.dynamic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DynamicProgrammingTest {

    @Test void fibonacci() {
        assertEquals(0, DynamicProgramming.fibonacci(0));
        assertEquals(1, DynamicProgramming.fibonacci(1));
        assertEquals(55, DynamicProgramming.fibonacci(10));
        assertEquals(6765, DynamicProgramming.fibonacci(20));
    }

    @Test void knapsack() {
        int[] weights = {2, 3, 4, 5};
        int[] values  = {3, 4, 5, 6};
        assertEquals(10, DynamicProgramming.knapsack(weights, values, 8));
    }

    @Test void lcs() {
        assertEquals(4, DynamicProgramming.lcs("AGGTAB", "GXTXAYB"));
        assertEquals(3, DynamicProgramming.lcs("ABCBDAB", "BDCAB"));
    }

    @Test void lis() {
        assertEquals(4, DynamicProgramming.lis(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        assertEquals(1, DynamicProgramming.lis(new int[]{3, 3, 3}));
    }

    @Test void coinChange() {
        assertEquals(3, DynamicProgramming.coinChange(new int[]{1, 5, 6, 9}, 11));
        assertEquals(-1, DynamicProgramming.coinChange(new int[]{2}, 3));
    }

    @Test void editDistance() {
        assertEquals(3, DynamicProgramming.editDistance("saturday", "sunday"));
        assertEquals(0, DynamicProgramming.editDistance("abc", "abc"));
    }

    @Test void maxSubarray() {
        assertEquals(6, DynamicProgramming.maxSubarray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        assertEquals(-1, DynamicProgramming.maxSubarray(new int[]{-3, -1, -2}));
    }
}

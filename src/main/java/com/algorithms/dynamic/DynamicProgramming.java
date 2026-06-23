package com.algorithms.dynamic;

/**
 * Classic dynamic programming problems.
 */
public class DynamicProgramming {

    // ── Fibonacci ───────────────────────────────────────────────────────────
    /** O(n) time, O(1) space */
    public static long fibonacci(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) { long c = a + b; a = b; b = c; }
        return b;
    }

    // ── 0/1 Knapsack ────────────────────────────────────────────────────────
    /** O(n * W) time and space */
    public static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w];
                if (weights[i - 1] <= w)
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - weights[i - 1]] + values[i - 1]);
            }
        }
        return dp[n][capacity];
    }

    // ── Longest Common Subsequence ──────────────────────────────────────────
    /** O(m * n) time and space */
    public static int lcs(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                dp[i][j] = (s1.charAt(i - 1) == s2.charAt(j - 1))
                    ? dp[i - 1][j - 1] + 1
                    : Math.max(dp[i - 1][j], dp[i][j - 1]);
        return dp[m][n];
    }

    // ── Longest Increasing Subsequence ──────────────────────────────────────
    /** O(n log n) time with patience sorting */
    public static int lis(int[] arr) {
        int[] tails = new int[arr.length];
        int len = 0;
        for (int x : arr) {
            int lo = 0, hi = len;
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                if (tails[mid] < x) lo = mid + 1; else hi = mid;
            }
            tails[lo] = x;
            if (lo == len) len++;
        }
        return len;
    }

    // ── Coin Change ─────────────────────────────────────────────────────────
    /** Minimum coins to make amount. O(n * amount). Returns -1 if impossible. */
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        java.util.Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++)
            for (int coin : coins)
                if (coin <= i) dp[i] = Math.min(dp[i], dp[i - coin] + 1);
        return dp[amount] > amount ? -1 : dp[amount];
    }

    // ── Edit Distance ───────────────────────────────────────────────────────
    /** Levenshtein distance. O(m * n) time and space. */
    public static int editDistance(String s, String t) {
        int m = s.length(), n = t.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;
        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                dp[i][j] = (s.charAt(i - 1) == t.charAt(j - 1))
                    ? dp[i - 1][j - 1]
                    : 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
        return dp[m][n];
    }

    // ── Maximum Subarray (Kadane's) ─────────────────────────────────────────
    /** O(n) time. Returns the maximum subarray sum. */
    public static int maxSubarray(int[] arr) {
        int maxSum = arr[0], cur = arr[0];
        for (int i = 1; i < arr.length; i++) {
            cur = Math.max(arr[i], cur + arr[i]);
            maxSum = Math.max(maxSum, cur);
        }
        return maxSum;
    }
}

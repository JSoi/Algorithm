package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/climbing-stairs-ii">climbing-stairs-ii</a>
 */
public class LC_climbing_stairs_ii {
    public int climbStairs(int n, int[] costs) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int c = 1; c <= 3; c++) {
                if (i - c < 0)
                    continue;
                dp[i] = Math.min(dp[i], dp[i - c] + costs[i - 1] + (c * c));
            }
        }
        return dp[n];
    }
}

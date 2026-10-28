package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/minimum-xor-path-in-a-grid">minimum-xor-path-in-a-grid</a>
 */
public class LC_minimum_xor_path_in_a_grid {
    public int minCost(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        final int max = (1 << 11) - 1;
        boolean[][][] dp = new boolean[r][c][max];
        dp[0][0][grid[0][0]] = true;
        int bf = grid[0][0];
        for (int j = 1; j < grid[0].length; j++) {
            bf ^= grid[0][j];
            dp[0][j][bf] = true;
        }
        bf = grid[0][0];
        for (int i = 1; i < grid.length; i++) {
            bf ^= grid[i][0];
            dp[i][0][bf] = true;
        }

        for (int i = 1; i < grid.length; i++) {
            for (int j = 1; j < grid[0].length; j++) {
                for (int a = 0; a < max; a++) {
                    if (dp[i - 1][j][a] || dp[i][j - 1][a])
                        dp[i][j][a ^ grid[i][j]] = true;
                }
            }
        }

        for (int answer = 0; answer < max; answer++) {
            if (dp[r - 1][c - 1][answer])
                return answer;
        }
        return 0;
    }
}

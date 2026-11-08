package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/count-servers-that-communicate">count-servers-that-communicate</a>
 */
public class LC_count_servers_that_communicate {
    public int countServers(int[][] grid) {
        // 2 * n * n
        int r = grid.length;
        int c = grid[0].length;
        int[] row = new int[r];
        int[] col = new int[c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 1) {
                    row[i]++;
                    col[j]++;
                }
            }
        }
        int answer = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 0)
                    continue;
                if (row[i] > 1 || col[j] > 1)
                    answer++;
            }
        }
        return answer;
    }
}

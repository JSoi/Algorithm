package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/count-islands-with-total-value-divisible-by-k">count-islands-with-total-value-divisible-by-k</a>
 */
public class LC_count_islands_with_total_value_divisible_by_k {
    private int r, c;
    private int[][] grid;
    private boolean[][] v;
    private static final int[][] move = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int countIslands(int[][] grid, int k) {
        this.grid = grid;
        r = grid.length;
        c = grid[0].length;
        v = new boolean[r][c];
        int answer = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (v[i][j] || grid[i][j] == 0) continue;
                v[i][j] = true;
                long islandSize = dfs(i, j);
                if (islandSize % k == 0) answer++;
            }
        }
        return answer;
    }

    private long dfs(int rr, int cc) {
        long cumulative = 0;
        for (int[] m : move) {
            int nR = m[0] + rr;
            int nC = m[1] + cc;
            if (!inRange(nR, nC) || v[nR][nC] || grid[nR][nC] == 0) continue;
            v[nR][nC] = true;
            cumulative += dfs(nR, nC);
        }
        return grid[rr][cc] + cumulative;
    }

    private boolean inRange(int rr, int cc) {
        return rr >= 0 && rr < r && cc >= 0 && cc < c;
    }
}

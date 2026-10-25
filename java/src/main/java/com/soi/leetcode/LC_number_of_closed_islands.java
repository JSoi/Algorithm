package com.soi.leetcode;

/**
* <a href="https://leetcode.com/problems/number-of-closed-islands">number-of-closed-islands</a>
*/
public class LC_number_of_closed_islands {
    private boolean[][] v;
    private int[][] grid;
    private int r, c;
    private final int[][] move = new int[][] { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

    public int closedIsland(int[][] grid) {
        // dfs
        int answer = 0;
        this.grid = grid;
        r = grid.length;
        c = grid[0].length;
        v = new boolean[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 1 || v[i][j]) {
                    continue;
                }
                v[i][j] = true;
                if(land(i,j)) answer++;
            }
        }
        return answer;
    }

    private boolean land(int rr, int cc) {
        boolean isLand = (rr > 0 && rr < r-1 && cc > 0 && cc < c-1);
        for(int[] m : move) {
            int nR = rr+m[0];
            int nC = cc+m[1];
            if(!inRange(nR, nC) || grid[nR][nC] == 1 || v[nR][nC]) continue;
            v[nR][nC] = true;
            isLand &= land(nR,nC);
        }
        return isLand;
    }

    private boolean inRange(int rr, int cc) {
        return rr >= 0 && rr < r && cc >= 0 && cc < c;
    }
}

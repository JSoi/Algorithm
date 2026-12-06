package com.soi.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <a href="https://leetcode.com/problems/valid-arrangement-of-pairs">valid-arrangement-of-pairs</a>
 */
public class LC_valid_arrangement_of_pairs {
    public static void main(String[] args) {
        int[][] pairs = {{5, 1}, {4, 5}, {11, 9}, {9, 4}};
        LC_valid_arrangement_of_pairs solution = new LC_valid_arrangement_of_pairs();
        int[][] result = solution.validArrangement(pairs);
        for (int[] pair : result) {
            System.out.println(Arrays.toString(pair));
        }
    }

    List<Integer>[] conn;
    private int[][] pairs;

    public int[][] validArrangement(int[][] pairs) {
        this.pairs = pairs;
        int n = pairs.length;
        conn = new List[n];
        for (int i = 0; i < n; i++) {
            conn[i] = new ArrayList<>();
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && pairs[i][1] == pairs[j][0]) {
                    conn[i].add(j);
                }
            }
        }
        for (int i = 0; i < n; i++) {
            boolean[] visited = new boolean[n];
            visited[i] = true;
            int[][] res = new int[n][2];
            res[0] = pairs[i];
            if (dfs(i, 0, visited, res)) {
                return res;
            }
        }
        return new int[0][0];
    }

    private boolean dfs(int idx, int filled, boolean[] visited, int[][] res) {
        if (filled == pairs.length - 1) {
            return true;
        }
        for (int next : conn[idx]) {
            if (visited[next]) continue;
            visited[next] = true;
            res[filled + 1] = pairs[next];
            if (dfs(next, filled + 1, visited, res)) {
                return true;
            }
            visited[next] = false;
        }
        return false;
    }
}

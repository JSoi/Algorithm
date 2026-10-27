package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/create-grid-with-exactly-one-path">create-grid-with-exactly-one-path</a>
 */
public class LC_create_grid_with_exactly_one_path {
    public String[] createGrid(int m, int n) {
        char[][] answer = new char[m][n];
        final char[] line = "#".repeat(n).toCharArray();
        for (int i = 0; i < n; i++) {
            answer[0][i] = '.';
        }
        for (int i = 1; i < m; i++) {
            Arrays.fill(answer[i], '#');
            answer[i][n - 1] = '.';
        }
        String[] str = new String[m];
        for (int i = 0; i < m; i++) {
            str[i] = new String(answer[i]);
        }
        return str;
    }
}

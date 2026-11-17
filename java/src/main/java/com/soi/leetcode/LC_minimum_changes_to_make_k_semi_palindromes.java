package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes">minimum-changes-to-make-k-semi-palindromes</a>
 */
public class LC_minimum_changes_to_make_k_semi_palindromes {
    private static final int IMP = Integer.MAX_VALUE / 2;

    public int minimumChanges(String s, int k) {
        int n = s.length();
        int[][] cost = new int[n][n];
        for (int[] c : cost) Arrays.fill(c, IMP);

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                cost[i][j] = cost(s, i, j);
            }
        }

        int[][] dp = new int[n + 1][k + 1];
        for (int[] d : dp) Arrays.fill(d, IMP);
        dp[0][0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int p = 1; p <= k; p++) {
                for (int prev = 0; prev <= i - 2; prev++) {
                    if (dp[prev][p - 1] == IMP && cost[prev][i - 1] == IMP) continue;
                    dp[i][p] = Math.min(dp[i][p], dp[prev][p - 1] + cost[prev][i - 1]);
                }
            }
        }
        return dp[n][k];
    }

    private static int cost(String s, int from, int to) {
        int length = to - from + 1;
        int minCost = IMP;
        for (int blockLen = 1; blockLen < length; blockLen++) {
            if (length % blockLen != 0) {
                continue;
            }
            int currentCost = 0;
            int totalBlocks = length / blockLen;
            int halfBlocks = totalBlocks / 2;

            for (int offset = 0; offset < blockLen; offset++) {
                int baseIndex = from + offset;
                for (int b = 0; b < halfBlocks; b++) {
                    int leftIdx = baseIndex + b * blockLen;
                    int rightIdx = baseIndex + (totalBlocks - 1 - b) * blockLen;
                    if (s.charAt(leftIdx) != s.charAt(rightIdx)) {
                        currentCost++;
                    }
                }
            }
            minCost = Math.min(minCost, currentCost);
        }

        return minCost;
    }

}

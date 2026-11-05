package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/longest-increasing-subsequence/">longest-increasing-subsequence</a>
 */
public class LC_longest_increasing_subsequence {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return 1;
        int[] length = new int[n];
        Arrays.fill(length, 1);
        int answer = 0;
        for (int i = 1; i < n; i++) {
            int max = 0;
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    max = Math.max(max, length[j]);
                }
            }
            length[i] = max + 1;
            answer = Math.max(answer, length[i]);
        }
        return answer;
    }
}

package com.soi.leetcode;

import java.util.List;

/**
 * <a href="https://leetcode.com/problems/minimum-positive-sum-subarray">minimum-positive-sum-subarray</a>
 */
public class LC_minimum_positive_sum_subarray {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int answer = Integer.MAX_VALUE;
        for (int i = 0; i <= n - l; i++) {
            int sum = 0;
            for (int j = 0; j < l; j++) {
                sum += nums.get(i + j);
            }
            if (sum > 0) answer = Math.min(answer, sum);
            for (int j = l; i + j < n && j < r; j++) {
                sum += nums.get(i + j);
                if (sum <= 0) continue;
                answer = Math.min(answer, sum);
            }
        }
        return answer == Integer.MAX_VALUE ? -1 : answer;
    }
}

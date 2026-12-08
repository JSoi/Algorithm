package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/minimum-average-difference">minimum-average-difference</a>
 */
public class LC_minimum_average_difference {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sumLeft = 0;
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }
        long min = Long.MAX_VALUE;
        int answer = 0;
        for (int i = 0; i < n; i++) {
            sumLeft += nums[i];
            long rightAvg = i == n - 1 ? 0 : (totalSum - sumLeft) / (n - i - 1);
            long leftAvg = sumLeft / (i + 1);
            long diff = Math.abs(leftAvg - rightAvg);
            if (min > diff) {
                min = diff;
                answer = i;
            }
        }
        return answer;
    }
}

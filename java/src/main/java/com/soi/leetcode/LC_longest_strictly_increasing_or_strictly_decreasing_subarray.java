package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/longest-strictly-increasing-or-strictly-decreasing-subarray">longest-strictly-increasing-or-strictly-decreasing-subarray</a>
 */
public class LC_longest_strictly_increasing_or_strictly_decreasing_subarray {
    public int longestMonotonicSubarray(int[] nums) {
        int n = nums.length;
        int answer = 1;
        for (int i = 0; i < n; i++) {
            int descCount = 1;
            int ascCount = 1;
            int j = i + 1;
            while (j < n && nums[i] != nums[j]) {
                int between = j - i;
                if (descCount == between & nums[j - 1] > nums[j]) {
                    descCount++;
                }
                if (ascCount == between & nums[j - 1] < nums[j]) {
                    ascCount++;
                }
                j++;
            }
            answer = Math.max(answer, Math.max(descCount, ascCount));
        }
        return answer;
    }
}

package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/minimum-score-by-changing-two-elements">minimum-score-by-changing-two-elements</a>
 */
public class LC_minimum_score_by_changing_two_elements {
    public int minimizeSum(int[] nums) {
        Arrays.sort(nums);
        int len = nums.length;
        return Math.min(Math.abs(nums[1] - nums[len - 2]),
                Math.min(Math.abs(nums[2] - nums[len - 1]), Math.abs(nums[len - 3] - nums[0])));
    }
}

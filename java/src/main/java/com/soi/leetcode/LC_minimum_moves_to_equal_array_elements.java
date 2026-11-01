package com.soi.leetcode;

/**
* <a href="https://leetcode.com/problems/minimum-moves-to-equal-array-elements">minimum-moves-to-equal-array-elements</a>
*/
public class LC_minimum_moves_to_equal_array_elements {
    public int minMoves(int[] nums) {
        int min = nums[0];
        long sum = 0;
        for (int num : nums) {
            min = Math.min(min, num);
            sum += num;
        }
        return (int)(sum - (long)nums.length * min);
    }
}

package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii">minimum-moves-to-equal-array-elements-ii</a>
 */
public class LC_minimum_moves_to_equal_array_elements_ii {
    public static void main(String[] args) {
        LC_minimum_moves_to_equal_array_elements_ii problem = new LC_minimum_moves_to_equal_array_elements_ii();
        assert problem.minMoves2(new int[]{1, 2, 3}) == 2;
        assert problem.minMoves2(new int[]{1, 10, 2, 9}) == 16;

    }

    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int median = nums[nums.length / 2];
        int moves = 0;
        for (int num : nums) {
            moves += Math.abs(num - median);
        }
        return moves;
    }
}

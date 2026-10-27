package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/single-number-ii">single-number-ii</a>
 */
public class LC_single_number_ii {
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);
        int num = nums[0];
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (num == nums[i]) {
                count++;
                continue;
            }
            if (count != 3)
                return num;
            num = nums[i];
            count = 1;
        }
        if (count == 1)
            return nums[nums.length - 1];
        return 0;
    }
}

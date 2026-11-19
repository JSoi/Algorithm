package com.soi.leetcode;

/**
* <a href="https://leetcode.com/problems/increasing-triplet-subsequence">increasing-triplet-subsequence</a>
*/
public class LC_increasing_triplet_subsequence {
    public boolean increasingTriplet(int[] nums) {
        int a = Integer.MAX_VALUE;
        int b = Integer.MAX_VALUE;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (nums[i] <= a) {
                a = nums[i];
            } else if (nums[i] <= b) {
                b = nums[i];
            } else if (nums[i] > b) {
                return true;
            }
        }
        return false;
    }
}

package com.soi.leetcode;


import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/next-permutation/">next-permutation</a>
 */
public class LC_next_permutation {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        LC_next_permutation solution = new LC_next_permutation();
        solution.nextPermutation(nums);
        System.out.println(Arrays.toString(nums));
    }

    public void nextPermutation(int[] nums) {
        // get asc point
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        if (i == -1) {
            Arrays.sort(nums);
            return;
        }
        int j = nums.length - 1;
        while (nums[j] <= nums[i]) {
            j--;
        }
        swap(nums, i, j);
        Arrays.sort(nums, i + 1, nums.length);
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
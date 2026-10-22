package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/minimum-operations-to-sort-a-permutation">minimum-operations-to-sort-a-permutation</a>
 */
public class LC_minimum_operations_to_sort_a_permutation {
    public static void main(String[] args) throws Exception {
        LC_minimum_operations_to_sort_a_permutation test = new LC_minimum_operations_to_sort_a_permutation();
        System.out.println(test.minOperations(new int[]{0, 2, 1})); // 2
        System.out.println(test.minOperations(new int[]{1, 0, 2})); // 2
        System.out.println(test.minOperations(new int[]{2, 0, 1, 3})); // -1
        System.out.println(test.minOperations(new int[]{1, 2, 0})); // 2
        System.out.println(test.minOperations(new int[]{1,2,3,4,0})); // 3
    }

    public int minOperations(int[] nums) {
        int n = nums.length;
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) {
            pos[nums[i]] = i;
        }
        int zeroPos = pos[0];
        if (isSorted(nums, 1, zeroPos)) { // ->
            return Math.min(zeroPos, n - zeroPos + 2);
        } else if (isSorted(nums, 0, zeroPos)) { // <-
            return Math.min(n - zeroPos, zeroPos + 2);
        } else {
            return -1;
        }
    }

    private boolean isSorted(int[] nums, int dir, int pos) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int p = (dir == 1 ? (i + pos) % n : (pos - i + n) % n);
            if (nums[p] != i) {
                return false;
            }
        }
        return true;
    }
}

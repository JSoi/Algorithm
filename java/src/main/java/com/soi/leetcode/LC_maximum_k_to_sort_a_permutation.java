package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/maximum-k-to-sort-a-permutation">maximum-k-to-sort-a-permutation</a>
 */
public class LC_maximum_k_to_sort_a_permutation {
    public int sortPermutation(int[] nums) {
        int answer = (1 << 50) - 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == i) continue;
            answer &= findCycleStatus(i, i, nums[i], nums);
            if (answer == 0) return 0;
        }
        return answer == (1 << 50) - 1 ? 0 : answer;
    }

    private int findCycleStatus(int curr, int start, int status, int[] nums) {
        int next = nums[curr];
        nums[curr] = curr; // fix nums array
        if (next == 0 || curr == start) {
            return next;
        }
        return findCycleStatus(next, start, status & next, nums);
    }ª
}

package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/sum-of-sortable-integers">sum-of-sortable-integers</a>
 */
public class LC_sum_of_sortable_integers {
    public static void main(String[] args) {
        int[] nums = {1, 2, 1};
        int result = new LC_sum_of_sortable_integers().sortableIntegers(nums);
        System.out.println(result);
    }

    private int n;
    private int[] sorted, nums;

    public int sortableIntegers(int[] nums) {
        int answer = 0;
        this.nums = nums;
        n = nums.length;

        sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) continue;
            if (checkBoundCyclic(k)) {
                answer += k;
            }
        }
        return answer;
    }

    private boolean checkBoundCyclic(int k) {
        int start = 0;
        while (start < n) {
            int end = start + k - 1;
            if (!isCyclic(start, end, k)) {
                return false;
            }
            start += k;
        }
        return true;
    }

    private boolean isCyclic(int start, int end, int k) {
        int increasePoint = -1;
        for (int i = start; i <= end; i++) {
            if (i > start && nums[i - 1] > nums[i]) {
                if (increasePoint != -1) { // more than one increase point
                    return false;
                }
                increasePoint = i;
            }
        }
        if (increasePoint == -1) { // no increase point, already sorted
            return sorted[start] == nums[start] && sorted[end] == nums[end];
        }
        for (int i = 0; i < k; i++) {
            int nPos = start + (increasePoint + i) % k;
            int sPos = start + i;
            if (nums[nPos] != sorted[sPos]) {
                return false;
            }
        }
        return true;
    }
}

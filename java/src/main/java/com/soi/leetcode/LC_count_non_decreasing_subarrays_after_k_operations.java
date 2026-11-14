package com.soi.leetcode;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Stack;

/**
 * <a href="https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations">count-non-decreasing-subarrays-after-k-operations</a>
 */
public class LC_count_non_decreasing_subarrays_after_k_operations {
    public static void main(String[] args) {
        LC_count_non_decreasing_subarrays_after_k_operations problem2 = new LC_count_non_decreasing_subarrays_after_k_operations();
        long result2 = problem2.countNonDecreasingSubarrays(new int[]{6, 3, 1, 3, 6}, 4);
        System.out.println("result2 = " + result2);
    }
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        long total = 0;
        long operations = 0;

        // {value, length}
        Deque<long[]> deque = new ArrayDeque<>();
        int right = n - 1;
        for (int left = n - 1; left >= 0; left--) {
            long val = nums[left];
            long count = 1;
            while (!deque.isEmpty() && deque.peekFirst()[0] <= val) {
                long[] front = deque.pollFirst();
                operations += (val - front[0]) * front[1];
                count += front[1];
            }
            deque.offerFirst(new long[]{val, count});
            while (operations > k && !deque.isEmpty()) {
                long[] back = deque.peekLast();
                operations -= (back[0] - nums[right]);
                back[1]--;
                if (back[1] == 0) {
                    deque.pollLast();
                }
                right--;
            }
            total += (right - left + 1);
        }

        return total;
    }
}

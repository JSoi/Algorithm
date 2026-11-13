package com.soi.leetcode;

import java.util.Arrays;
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
        long total = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            Stack<Integer> stack = new Stack<>();
            stack.push(nums[i]);
            long operations = 0;
            int j;
            for (j = i + 1; j < n; j++) {
                if (stack.peek() > nums[j]) {
                    operations += stack.peek() - nums[j];
                    if (operations > k) {
                        break;
                    }
                } else {
                    stack.push(nums[j]);
                }
            }
            total += j - i;
        }
        return total;
    }
}

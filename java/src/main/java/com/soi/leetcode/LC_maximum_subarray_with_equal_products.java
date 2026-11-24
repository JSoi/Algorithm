package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/maximum-subarray-with-equal-products">maximum-subarray-with-equal-products</a>
 */
public class LC_maximum_subarray_with_equal_products {
    public int maxLength(int[] nums) {
        int n = nums.length;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            int gcd = nums[i];
            int lcm = nums[i];
            int pro = nums[i];

            for (int j = i + 1; j < n; j++) {
                pro *= nums[j];
                gcd = gcd(gcd, nums[j]);
                lcm = lcm(lcm, nums[j]);

                if (pro == lcm * gcd) {
                    answer = Math.max(answer, j - i + 1);
                }
            }
        }
        return answer;
    }

    public int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }
}

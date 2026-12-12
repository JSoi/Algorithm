package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement">maximum-product-of-three-elements-after-one-replacement</a>
 */
public class LC_maximum_product_of_three_elements_after_one_replacement {
    public long maxProduct(int[] nums) {
        int a = 0;
        int b = 0;
        for (int num : nums) {
            int abs = Math.abs(num);
            if (abs >= a) {
                int temp = a;
                a = abs;
                b = temp;
            } else if (abs >= b) {
                b = abs;
            }
        }
        return 100_000 * (long) a * b;
    }
}

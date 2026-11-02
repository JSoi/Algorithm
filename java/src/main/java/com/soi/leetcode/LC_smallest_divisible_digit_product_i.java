package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/smallest-divisible-digit-product-i">smallest-divisible-digit-product-i</a>
 */
public class LC_smallest_divisible_digit_product_i {
    public int smallestNumber(int n, int t) {
        int answer = n;
        while (product(answer) % t != 0) {
            answer++;
        }
        return answer;
    }

    private int product(int a) {
        int result = 1;
        while (a > 0) {
            result *= a % 10;
            if (result == 0) return result;
            a /= 10;
        }
        return result;
    }
}

package com.soi.leetcode;

/**
* <a href="https://leetcode.com/problems/calculate-digit-sum-of-a-string">calculate-digit-sum-of-a-string</a>
*/
public class LC_calculate_digit_sum_of_a_string {
    public String digitSum(String s, int k) {
        while (s.length() > k) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); i += k) {
                String split = s.substring(i, Math.min(i + k, s.length()));
                int sum = 0;
                for (char ss : split.toCharArray()) {
                    sum += ss - '0';
                }
                sb.append(sum);
            }
            s = sb.toString();
        }
        return s;
    }
}

package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/greatest-common-divisor-of-strings">greatest-common-divisor-of-strings</a>
 */
public class LC_greatest_common_divisor_of_strings {
    public String gcdOfStrings(String str1, String str2) {
        int len1 = str1.length();
        int len2 = str2.length();
        int len = Math.max(len1, len2);
        while (len > 0) {
            if (len1 % len == 0 && len2 % len == 0) {
                String regex = str1.substring(0, len);
                if (str1.replaceAll(regex, "").isEmpty() && str2.replaceAll(regex, "").isEmpty()) return regex;
            }
            len--;
        }
        return "";
    }
}

package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/check-if-all-as-appears-before-all-bs">check-if-all-as-appears-before-all-bs</a>
 */
public class LC_check_if_all_as_appears_before_all_bs {
    public boolean checkString(String s) {
        int lastB = Integer.MAX_VALUE;
        int lastA = Integer.MAX_VALUE;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'a') lastA = i;
            if (c == 'b') lastB = i;
            if (lastA != Integer.MAX_VALUE && lastB < lastA) return false;
        }
        return true;
    }
}

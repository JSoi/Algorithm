package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/subsequence-after-one-replacement">subsequence-after-one-replacement</a>
 */
public class LC_subsequence_after_one_replacement {
    public boolean canMakeSubsequence(String s, String t) {
        int tLen = t.length();
        int sLen = s.length();
        if (sLen > tLen)
            return false;
        if (t.contains(s))
            return true;

        int still = 0;
        int move = 0;
        for (int i = 0; i < tLen; i++) {
            char tChar = t.charAt(i);
            if (still < sLen && tChar == s.charAt(still)) still++;
            still = Math.max(still, move + 1);
            if (move < sLen && tChar == s.charAt(move)) move++;
            if (still == sLen) return true;
        }
        return false;
    }
}

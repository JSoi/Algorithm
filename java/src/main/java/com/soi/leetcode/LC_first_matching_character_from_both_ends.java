package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/first-matching-character-from-both-ends">first-matching-character-from-both-ends</a>
 */
public class LC_first_matching_character_from_both_ends {
    public int firstMatchingIndex(String s) {
        int idx = 0;
        int len = s.length();
        while (idx < (len + 1) / 2) {
            if (s.charAt(idx) == s.charAt(len - 1 - idx)) {
                return idx;
            }
            idx++;
        }
        return -1;
    }
}

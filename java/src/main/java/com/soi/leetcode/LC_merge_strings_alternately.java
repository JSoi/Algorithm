package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/merge-strings-alternately">merge-strings-alternately</a>
 */
public class LC_merge_strings_alternately {
    public String mergeAlternately(String word1, String word2) {
        int a1 = 0;
        int a2 = 0;
        StringBuilder sb = new StringBuilder();
        while (a1 < Math.min(word1.length(), word2.length())) {
            sb.append(word1.charAt(a1++));
            sb.append(word2.charAt(a2++));
        }
        while (a1 < word1.length()) {
            sb.append(word1.charAt(a1++));
        }
        while (a2 < word2.length()) {
            sb.append(word2.charAt(a2++));
        }
        return sb.toString();
    }
}

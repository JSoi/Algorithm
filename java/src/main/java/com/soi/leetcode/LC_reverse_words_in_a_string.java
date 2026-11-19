package com.soi.leetcode;

/**
* <a href="https://leetcode.com/problems/reverse-words-in-a-string">reverse-words-in-a-string</a>
*/
public class LC_reverse_words_in_a_string {
    public String reverseWords(String s) {
        s = s.replaceAll("\\s+", " ");
        s = s.trim();
        StringBuilder sb = new StringBuilder();
        String[] strs = s.split(" ");
        for (int i = strs.length - 1; i >= 0; i--) {
            sb.append(strs[i]).append(" ");
        }
        return sb.toString().trim();
    }
}

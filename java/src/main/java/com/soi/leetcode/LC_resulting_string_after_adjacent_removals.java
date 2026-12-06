package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/resulting-string-after-adjacent-removals">resulting-string-after-adjacent-removals</a>
 */
public class LC_resulting_string_after_adjacent_removals {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        int idx = 0;
        while (idx < sb.length() - 1) {
            if (isAdjacent(sb.charAt(idx), sb.charAt(idx + 1))) {
                sb.delete(idx, idx + 2);
                if (idx > 0) idx--;
            } else {
                idx++;
            }
        }
        return sb.toString();
    }

    boolean isAdjacent(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == ('z' - 'a');
    }
}

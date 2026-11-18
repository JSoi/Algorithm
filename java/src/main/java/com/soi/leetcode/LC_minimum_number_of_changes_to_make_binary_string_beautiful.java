package com.soi.leetcode;

/**
* <a href="https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful">minimum-number-of-changes-to-make-binary-string-beautiful</a>
*/
public class LC_minimum_number_of_changes_to_make_binary_string_beautiful {
    public int minChanges(String s) {
        int n = s.length();
        int count = 0;
        for (int i = 0; i < n; i += 2) {
            if (s.charAt(i) != s.charAt(i + 1))
                count++;
        }
        return count;
    }
}

package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/minimum-operations-to-sort-a-string">minimum-operations-to-sort-a-string</a>
 */
public class LC_minimum_operations_to_sort_a_string {
    public static void main(String[] args) {
        LC_minimum_operations_to_sort_a_string lcMinimumOperationsToSortAString = new LC_minimum_operations_to_sort_a_string();
        lcMinimumOperationsToSortAString.minOperations("cab");

    }

    public int minOperations(String s) {
        char[] chars = s.toCharArray();
        char[] sortedChars = s.toCharArray();

        Arrays.sort(sortedChars);

        String sorted = new String(sortedChars);
        if (s.equals(sorted))
            return 0;

        if (s.length() == 2) {
            return -1;
        }

        int len = s.length();

        if (sortedChars[0] == chars[0] || sortedChars[len - 1] == chars[len - 1]) {
            return 1;
        }

        if (sortedChars[len - 1] == chars[0] && sortedChars[0] == chars[len - 1] && sortedChars[0] != sortedChars[1]
                && sortedChars[len - 1] != sortedChars[len - 2]) {
            return 3;
        }
        return 2;
    }
}

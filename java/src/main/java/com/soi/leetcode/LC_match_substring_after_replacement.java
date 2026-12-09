package com.soi.leetcode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * <a href="https://leetcode.com/problems/match-substring-after-replacement">match-substring-after-replacement</a>
 */
public class LC_match_substring_after_replacement {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> replacements = new HashMap<>();
        for (char[] mapping : mappings) {
            replacements.computeIfAbsent(mapping[0], k -> new HashSet<>()).add(mapping[1]);
        }
        StringBuilder sb = new StringBuilder();
        char[] subArr = sub.toCharArray();
        char[] sArr = s.toCharArray();
        for (int i = 0; i <= sArr.length - subArr.length; i++) {
            if (isMatch(sArr, subArr, i, replacements)) {
                return true;
            }
        }
        return false;
    }

    private boolean isMatch(char[] sArr, char[] subArr, int start, Map<Character, Set<Character>> replacements) {
        for (int i = 0; i < subArr.length; i++) {
            if (sArr[start + i] == subArr[i])
                continue;
            if (replacements.get(subArr[i]) == null ||
                    !replacements.get(subArr[i]).contains(sArr[start + i]))
                return false;
        }
        return true;
    }
}

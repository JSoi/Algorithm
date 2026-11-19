package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/string-compression">string-compression</a>
 */
public class LC_string_compression {
    public int compress(char[] chars) {
        int len = chars.length;
        if (len == 1) return 1;
        int writeIdx = 0;
        int totalCount = 0;
        int i = 0;
        while (i < len) {
            totalCount++;
            char curr = chars[i];
            int count = 1;
            int countIdx = i + 1;
            while (countIdx < len && curr == chars[countIdx]) {
                count++;
                countIdx++;
            }
            chars[writeIdx] = curr;
            if (count > 1) {
                String countStr = String.valueOf(count);
                totalCount += countStr.length();
                for (char c : countStr.toCharArray()) {
                    chars[writeIdx + 1] = c;
                    writeIdx++;
                }
            }
            writeIdx += 1;
            i = countIdx;
        }
        return totalCount;
    }
}

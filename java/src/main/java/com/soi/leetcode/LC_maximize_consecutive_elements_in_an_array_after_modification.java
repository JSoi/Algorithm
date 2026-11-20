package com.soi.leetcode;

import java.util.Arrays;

/**
* <a href="https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification">maximize-consecutive-elements-in-an-array-after-modification</a>
*/
public class LC_maximize_consecutive_elements_in_an_array_after_modification {
    public int maxSelectedElements(int[] nums) {
        int len = nums.length;
        Arrays.sort(nums);
        int[][] dp = new int[len][2];
        dp[0][0] = dp[0][1] = 1;
        int answer = 1;
        for (int i = 1; i < len; i++) {
            dp[i][0] = dp[i][1] = 1;
            int diff = nums[i] - nums[i - 1];
            if (diff == 0) {
                dp[i][1] = dp[i - 1][0] + 1;
                dp[i][0] = dp[i - 1][0];
            } else if (diff == 1) { // smaller one needs to add
                // if i-1 is adjusted
                dp[i][0] = dp[i - 1][0] + 1;
                dp[i][1] = dp[i - 1][1] + 1;
            } else if (diff == 2) {
                dp[i][0] = dp[i - 1][1] + 1;
            }
            answer = Math.max(answer, Math.max(dp[i][0], dp[i][1]));
        }
        return answer;
    }
}

package com.soi.leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * <a href="https://leetcode.com/problems/smallest-unique-subarray">smallest-unique-subarray</a>
 */
public class LC_smallest_unique_subarray {
    private static final long MOD = 1_000_000_007L;
    private static final long BASE = 1_000_003L;
    private long[] pow;
    private int[] nums;

    public int smallestUniqueSubarray(int[] nums) {
        this.nums = nums;
        int n = nums.length;

        pow = new long[n + 1];
        pow[0] = 1;
        for (int i = 1; i <= n; i++) {
            pow[i] = (pow[i - 1] * BASE) % MOD;
        }

        int leftLen = 1;
        int rightLen = n;
        int answer = -1;
        while (leftLen <= rightLen) {
            int mid = leftLen + (rightLen - leftLen) / 2;
            if (isUnique(mid)) {
                answer = mid;
                rightLen = mid - 1;
            } else {
                leftLen = mid + 1;
            }
        }
        return answer;
    }

    private boolean isUnique(int len) {
        long cur = 0;
        for (int i = 0; i < len; i++) {
            cur = (cur * BASE + nums[i]) % MOD;
        }
        Map<Long, Integer> map = new HashMap<>();
        map.put(cur, 1);
        for (int i = 1; i <= nums.length - len; i++) {
            long sub = (pow[len - 1] * (nums[i - 1] % MOD)) % MOD;
            long prevRemoved = (cur - sub + MOD) % MOD;
            cur = (prevRemoved * BASE + (nums[i + len - 1] % MOD)) % MOD;
            map.merge(cur, 1, Integer::sum);
        }
        return map.containsValue(1);
    }
}

package com.soi.leetcode;

import java.util.Arrays;
import java.util.TreeMap;

/**
 * <a href="https://leetcode.com/problems/minimum-operations-to-make-elements-within-k-subarrays-equal">minimum-operations-to-make-elements-within-k-subarrays-equal</a>
 */
public class LC_minimum_operations_to_make_elements_within_k_subarrays_equal {
    public static void main(String[] args) {
        LC_minimum_operations_to_make_elements_within_k_subarrays_equal problem = new LC_minimum_operations_to_make_elements_within_k_subarrays_equal();
        long result = problem.minOperations(new int[]{5, -2, 1, 3, 7, 3, 6, 4, -1}, 3, 2);
        long result2 = problem.minOperations(new int[]{9, -2, -2, -2, 1, 5}, 2, 2);
        long result3 = problem.minOperations(new int[]{17, -1}, 2, 1);
        System.out.println("result = " + result);
        System.out.println("result2 = " + result2);
        System.out.println("result3 = " + result3);
    }
    public static final long IMP = 100_000_000_000L;
    private long[][] dp;
    private int n;

    public long minOperations(int[] nums, int x, int k) {
        this.n = nums.length;
        dp = new long[n][k + 1];
        for (long[] dd : dp) {
            Arrays.fill(dd, IMP);
        }
        // init
        MedianHelper median = new MedianHelper(x, nums);
        dp[x - 1][1] = median.operationCount();
        for (int i = x; i < n; i++) {
            median.remove(nums[i - x]);
            median.add(nums[i]);
            long opCount = median.operationCount();
            dp[i][1] = Math.min(dp[i - 1][1], opCount);
            for (int j = 2; j <= k; j++) {
                dp[i][j] = Math.min(dp[i - 1][j], dp[i - x][j - 1] + opCount);
            }
        }
        return dp[n - 1][k] == IMP ? -1 : dp[n - 1][k];
    }

    private static class MedianHelper {
        private TreeMap<Integer, Integer> upper;
        private TreeMap<Integer, Integer> lower;
        private long upperSum, lowerSum;
        private int x, upperSize, lowerSize, upperCount, lowerCount;

        public MedianHelper(int x, int[] nums) {
            this.x = x;
            upper = new TreeMap<>();
            lower = new TreeMap<>();

            this.lowerSize = (x + 1) / 2;
            this.upperSize = x / 2;

            for (int i = 0; i < x; i++) {
                add(nums[i]);
            }
        }

        private void add(int num) {
            if (lower.isEmpty() || num <= lower.lastKey()) {
                lower.put(num, lower.getOrDefault(num, 0) + 1);
                lowerSum += num;
                lowerCount++;
            } else {
                upper.put(num, upper.getOrDefault(num, 0) + 1);
                upperSum += num;
                upperCount++;
            }
            balance();
        }

        private void remove(int num) {
            if (lower.containsKey(num)) {
                int cnt = lower.get(num);
                if (cnt == 1) {
                    lower.remove(num);
                } else {
                    lower.put(num, cnt - 1);
                }
                lowerSum -= num;
                lowerCount--;
            } else {
                int cnt = upper.get(num);
                if (cnt == 1) {
                    upper.remove(num);
                } else {
                    upper.put(num, cnt - 1);
                }
                upperSum -= num;
                upperCount--;
            }
            balance();
        }

        private void balance() {
            while (lowerCount < lowerSize && !upper.isEmpty()) {
                int moved = upper.firstKey();
                int cnt = upper.get(moved);
                if (cnt == 1) {
                    upper.remove(moved);
                } else {
                    upper.put(moved, cnt - 1);
                }
                upperSum -= moved;
                upperCount--;

                lower.put(moved, lower.getOrDefault(moved, 0) + 1);
                lowerSum += moved;
                lowerCount++;
            }

            while (lowerCount > lowerSize && !lower.isEmpty()) {
                int moved = lower.lastKey();
                int cnt = lower.get(moved);
                if (cnt == 1) {
                    lower.remove(moved);
                } else {
                    lower.put(moved, cnt - 1);
                }
                lowerSum -= moved;
                lowerCount--;

                upper.put(moved, upper.getOrDefault(moved, 0) + 1);
                upperSum += moved;
                upperCount++;
            }
        }

        private int median() {
            return lower.lastKey();
        }

        private long operationCount() {
            int median = median();
            return (long) median * lowerSize - lowerSum + upperSum - (long) median * upperSize;
        }
    }
}

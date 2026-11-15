package com.soi.leetcode;

/**
* <a href="https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum">number-of-sub-arrays-with-odd-sum</a>
*/
public class LC_number_of_sub_arrays_with_odd_sum {
    private static final int MOD = 1_000_000_007;

    public int numOfSubarrays(int[] arr) {
        int n = arr.length;
        int[] oddCounts = new int[n];
        int[] evenCounts = new int[n];
        if (arr[0] % 2 == 0)
            evenCounts[0] = 1;
        else
            oddCounts[0] = 1;
        int answer = oddCounts[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] % 2 == 0) {
                evenCounts[i] = (1 + evenCounts[i - 1]) % MOD;
                oddCounts[i] = oddCounts[i - 1];
            } else { // odd
                oddCounts[i] = (1 + evenCounts[i - 1]) % MOD;
                evenCounts[i] = oddCounts[i - 1];
            }
            answer = (answer + oddCounts[i]) % MOD;
        }
        return answer;
    }
}

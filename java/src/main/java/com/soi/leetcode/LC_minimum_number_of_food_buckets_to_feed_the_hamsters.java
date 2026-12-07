package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters">minimum-number-of-food-buckets-to-feed-the-hamsters</a>
 */
public class LC_minimum_number_of_food_buckets_to_feed_the_hamsters {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        if (n == 1)
            return arr[0] == 'H' ? -1 : 0;
        int answer = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 'H') {
                continue;
            }
            int bf = i - 1;
            int af = i + 1;
            if ((bf >= 0 && arr[bf] == 'B') || (af < n && arr[af] == 'B')) {
                continue;
            }
            if (af < n && arr[af] == '.') {
                arr[af] = 'B';
                answer++;
            } else if (bf >= 0 && arr[bf] == '.') {
                arr[bf] = 'B';
                answer++;
            } else {
                return -1;
            }
        }
        return answer;
    }
}

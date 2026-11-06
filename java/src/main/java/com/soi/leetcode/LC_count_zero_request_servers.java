package com.soi.leetcode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
* <a href="https://leetcode.com/problems/count-zero-request-servers">count-zero-request-servers</a>
*/
public class LC_count_zero_request_servers {
    public static void main(String[] args) {
        LC_count_zero_request_servers problem = new LC_count_zero_request_servers();
        int[][] logs = new int[][]{{1, 3}, {2, 6}, {1, 5}};
        int[] queries = new int[]{10, 11};
        int[] answer = problem.countServers(3, logs, 5, queries);
        System.out.println(Arrays.toString(answer));
    }

    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        Arrays.sort(logs, (a, b) -> (a[1] == b[1] ? a[0] - b[0] : a[1] - b[1]));
        int[][] sortedQueries = new int[queries.length][2];
        for (int i = 0; i < queries.length; i++) {
            sortedQueries[i][0] = i;
            sortedQueries[i][1] = queries[i];
        }
        Arrays.sort(sortedQueries, Comparator.comparingInt(a -> a[1]));

        // counter map
        int[] answer = new int[queries.length];
        Map<Integer, Integer> countMap = new HashMap<>();
        int left = 0;
        int right = 0;
        for (int[] query : sortedQueries) {
            int lowerBound = query[1] - x;
            int upperBound = query[1];
            while (right < logs.length && upperBound >= logs[right][1]) {
                int key = logs[right][0];
                countMap.put(key, countMap.getOrDefault(key, 0) + 1);
                right++;
            }
            while (left < logs.length && lowerBound > logs[left][1]) {
                int key = logs[left][0];
                countMap.put(key, countMap.get(key) - 1);
                if (countMap.get(key) == 0) {
                    countMap.remove(key);
                }
                left++;
            }
            answer[query[0]] = n - countMap.size();
        }
        return answer;
    }
}

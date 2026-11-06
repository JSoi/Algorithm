package com.soi.leetcode;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
* <a href="https://leetcode.com/problems/count-zero-request-servers">count-zero-request-servers</a>
*/
public class LC_count_zero_request_servers {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        // treemap
        int[] answer = new int[queries.length];
        TreeMap<Integer, Set<Integer>> treeMap = new TreeMap<>();
        for (int[] log : logs) {
            int serverId = log[0];
            int time = log[1];
            treeMap.computeIfAbsent(time, k -> new HashSet<>()).add(serverId);
        }
        for (int i = 0; i < queries.length; i++) {
            int queryTime = queries[i];
            int startTime = queryTime - x;
            Set<Integer> activeServers = new HashSet<>();
            for (Map.Entry<Integer, Set<Integer>> entry : treeMap.subMap(startTime, true, queryTime, true).entrySet()) {
                activeServers.addAll(entry.getValue());
            }
            answer[i] = n - activeServers.size();
        }
        return answer;
    }
}

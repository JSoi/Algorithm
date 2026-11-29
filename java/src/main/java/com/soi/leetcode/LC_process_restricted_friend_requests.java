package com.soi.leetcode;

import java.util.stream.IntStream;

/**
 * <a href="https://leetcode.com/problems/process-restricted-friend-requests">process-restricted-friend-requests</a>
 */
public class LC_process_restricted_friend_requests {
    private int[] parent;
    private int[][] restrictions;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = IntStream.rangeClosed(0, n - 1).toArray();
        this.restrictions = restrictions;
        boolean[] answer = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int[] request = requests[i];
            int parentA = findParent(request[0]);
            int parentB = findParent(request[1]);
            if (!isRestricted(request[0], parentB) && parentA != parentB) {
                union(parentA, parentB);
                answer[i] = true;
            }
        }
        return answer;
    }

    private boolean isRestricted(int a, int b) {
        for (int[] restriction : restrictions) {
            int r1 = findParent(restriction[0]);
            int r2 = findParent(restriction[1]);
            if (Math.min(r1, r2) == Math.min(a, b) && Math.max(r1, r2) == Math.max(a, b)) {
                return false;
            }
        }
        return true;
    }

    private int findParent(int target) {
        if (parent[target] == target) {
            return target;
        }
        return parent[target] = findParent(parent[target]);
    }

    private void union(int a, int b) { // smaller -> parent
        int parentA = findParent(a);
        int parentB = findParent(b);
        parent[Math.max(parentA, parentB)] = Math.min(parentA, parentB);
    }
}

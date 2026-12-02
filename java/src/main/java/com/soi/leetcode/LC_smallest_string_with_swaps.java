package com.soi.leetcode;

import java.util.*;
import java.util.stream.IntStream;

/**
 * <a href="https://leetcode.com/problems/smallest-string-with-swaps">smallest-string-with-swaps</a>
 */
public class LC_smallest_string_with_swaps {
    public static void main(String[] args) {
        String s = "dcab";
        List<List<Integer>> pairs = Arrays.asList(
                Arrays.asList(0, 3),
                Arrays.asList(1, 2),
                Arrays.asList(0, 2)
        );
        LC_smallest_string_with_swaps solution = new LC_smallest_string_with_swaps();
        System.out.println(solution.smallestStringWithSwaps(s, pairs));
    }

    private int n;
    private int[] parent;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        this.n = s.length();
        this.parent = IntStream.range(0, n).toArray();

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, PriorityQueue<Character>> group = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            group.computeIfAbsent(root, k -> new PriorityQueue<>()).add(s.charAt(i));
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            sb.append(group.get(root).poll());
        }
        return sb.toString();
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}

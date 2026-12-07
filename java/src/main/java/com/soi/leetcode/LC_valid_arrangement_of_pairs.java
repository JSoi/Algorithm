package com.soi.leetcode;

import java.util.*;

/**
 * <a href="https://leetcode.com/problems/valid-arrangement-of-pairs">valid-arrangement-of-pairs</a>
 */
public class LC_valid_arrangement_of_pairs {
    public static void main(String[] args) {
        int[][] pairs = {{5, 1}, {4, 5}, {11, 9}, {9, 4}};
        LC_valid_arrangement_of_pairs solution = new LC_valid_arrangement_of_pairs();
        int[][] result = solution.validArrangement(pairs);
        for (int[] pair : result) {
            System.out.println(Arrays.toString(pair));
        }
    }

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>(); // out - in

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            degree.merge(p[0], 1, Integer::sum);
            degree.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : degree.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int cur = stack.peek();
            Deque<Integer> next = graph.get(cur);
            if (next != null && !next.isEmpty()) {
                stack.push(next.poll());
            } else {
                path.add(stack.pop());
            }
        }
        Collections.reverse(path);
        int n = pairs.length;
        int[][] res = new int[n][2];
        for (int i = 0; i < n; i++) {
            res[i][0] = path.get(i);
            res[i][1] = path.get(i + 1);
        }
        return res;
    }
}

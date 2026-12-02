package com.soi.leetcode;

import java.util.*;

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

    private boolean[] visited;
    private List<Integer>[] graph;
    List<Integer> idxes;
    List<Character> chars;
    private int n;
    private char[] arr;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        this.n = s.length();
        this.visited = new boolean[n];
        this.graph = new List[n];
        this.arr = s.toCharArray();
        for (int i = 0; i < n; i++) {
            this.graph[i] = new ArrayList<>();
        }
        for (List<Integer> pair : pairs) {
            graph[pair.get(0)].add(pair.get(1));
            graph[pair.get(1)].add(pair.get(0));
        }

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            idxes = new ArrayList<>();
            chars = new ArrayList<>();
            dfs(i);
            sort();
        }
        return new String(arr);
    }

    private void sort() {
        chars.sort(null);
        Collections.sort(idxes);
        for (int i = 0; i < idxes.size(); i++) {
            arr[idxes.get(i)] = chars.get(i);
        }
    }

    void dfs(int idx) {
        visited[idx] = true;
        idxes.add(idx);
        chars.add(arr[idx]);
        for (int neighbor : graph[idx]) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                dfs(neighbor);
            }
        }
    }

}

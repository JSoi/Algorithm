package com.soi.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <a href="https://leetcode.com/problems/find-subtree-sizes-after-changes">find-subtree-sizes-after-changes</a>
 */
public class LC_find_subtree_sizes_after_changes {
    private List<Integer>[] conn;
    private List<Integer>[] tree;
    private String s;
    private int[] answer;
    private int[] trace;

    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        this.s = s;
        this.answer = new int[n];
        this.trace = new int[26];
        this.conn = new ArrayList[n];
        this.tree = new ArrayList[n];

        Arrays.fill(answer, 1);
        Arrays.fill(trace, -1);

        for (int i = 0; i < n; i++) {
            conn[i] = new ArrayList<>();
            tree[i] = new ArrayList<>();
        }

        int root = -1;
        for (int i = 0; i < n; i++) {
            if (parent[i] == -1) {
                root = i;
            } else {
                conn[parent[i]].add(i);
            }
        }
        dfs(root);
        countChild(root);
        return answer;
    }

    private int countChild(int node) {
        answer[node] = 1;
        for (int child : tree[node]) {
            answer[node] += countChild(child);
        }
        return answer[node];
    }

    private void dfs(int curr) {
        int charIdx = s.charAt(curr) - 'a';
        int temp = trace[charIdx];
        trace[charIdx] = curr;

        for (int next : conn[curr]) {
            dfs(next);
            int nextCharIdx = s.charAt(next) - 'a';
            int targetAncestor = trace[nextCharIdx];
            if (targetAncestor != -1) {
                tree[targetAncestor].add(next);
            } else {
                tree[curr].add(next);
            }
        }
        trace[charIdx] = temp;
    }
}

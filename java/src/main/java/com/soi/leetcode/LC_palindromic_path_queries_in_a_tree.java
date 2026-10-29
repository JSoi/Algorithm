package com.soi.leetcode;

import java.util.*;

/**
 * <a href="https://leetcode.com/problems/palindromic-path-queries-in-a-tree">palindromic-path-queries-in-a-tree</a>
 */
public class LC_palindromic_path_queries_in_a_tree {
    public static void main(String[] args) {
        LC_palindromic_path_queries_in_a_tree lcPalindromicPathQueriesInATree = new LC_palindromic_path_queries_in_a_tree();
//        List<Boolean> jjh = lcPalindromicPathQueriesInATree.palindromePath(3, new int[][]{{0, 1}, {0, 2}}, "jjh", new String[]{"query 2 2"});
        List<Boolean> jjh = lcPalindromicPathQueriesInATree.palindromePath(3, new int[][]{{0, 1}, {0, 2}}, "onm", new String[]{"query 0 1"});
        System.out.println(jjh);
    }

    private List<Integer>[] conn;
    private String s;

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        this.s = s;
        conn = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            conn[i] = new ArrayList();
        }
        for (int[] e : edges) {
            int from = e[0];
            int to = e[1];
            conn[from].add(to);
            conn[to].add(from);
        }
        char[] chars = s.toCharArray();
        List<Boolean> answer = new ArrayList<>();

        for (String q : queries) {
            StringTokenizer tok = new StringTokenizer(q, " ");
            if (tok.nextToken().equals("query")) {
                int start = Integer.parseInt(tok.nextToken());
                int end = Integer.parseInt(tok.nextToken());
                String result = bfs(start, end, new boolean[n]);
                System.out.println("result = " + result);
                answer.add(isPalindrome(result) ? Boolean.TRUE : Boolean.FALSE);
            } else { // update
                int idx = Integer.parseInt(tok.nextToken());
                String value = tok.nextToken();
                chars[idx] = value.charAt(0);
                this.s = String.valueOf(chars);
            }
        }
        return answer;
    }

    private String bfs(int start, int end, boolean[] visit) {
        Queue<Node> queue = new LinkedList<>();
        visit[start] = true;
        queue.offer(new Node(start, String.valueOf(s.charAt(start))));
        while (!queue.isEmpty()) {
            Node latest = queue.poll();
            if (latest.node == end) return latest.curr;
            for (int next : conn[latest.node]) {
                if(visit[next]) continue;
                visit[next] = true;
                queue.offer(new Node(next, latest.curr + s.charAt(next)));
            }
        }
        return "";
    }

    private boolean isPalindrome(String ss) {
        int status = 0;
        for (char c : ss.toCharArray()) {
            status ^= (1 << (c - 'a'));
        }
        if (ss.length() % 2 == 0) {
            return Integer.bitCount(status) == 0;
        } else {
            return Integer.bitCount(status) == 1;
        }
    }

    private static class Node {
        private int node;
        private String curr;

        public Node(int node, String curr) {
            this.node = node;
            this.curr = curr;
        }
    }
}

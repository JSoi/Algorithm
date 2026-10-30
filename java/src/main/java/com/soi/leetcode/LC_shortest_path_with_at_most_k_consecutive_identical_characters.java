package com.soi.leetcode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

/**
 * <a href="https://leetcode.com/problems/shortest-path-with-at-most-k-consecutive-identical-characters">shortest-path-with-at-most-k-consecutive-identical-characters</a>
 */
public class LC_shortest_path_with_at_most_k_consecutive_identical_characters {
    public static void main(String[] args) throws Exception {
        TestData data = init("lc/3970_2.txt");
        LC_shortest_path_with_at_most_k_consecutive_identical_characters problem =
                new LC_shortest_path_with_at_most_k_consecutive_identical_characters();

        int result = problem.shortestPath(data.n, data.edges, data.labels, data.k);
        System.out.println("result = " + result);
        System.out.println("answer = " + data.answer);
    }

    static class TestData {
        int n, k, answer;
        int[][] edges;
        String labels;
    }

    static TestData init(String path) throws IOException {
        TestData data = new TestData();
        try (InputStream is = ClassLoader.getSystemResource(path).openStream()) {
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            data.n = Integer.parseInt(br.readLine());
            data.edges = parseStr(br.readLine());
            data.labels = br.readLine();
            data.k = Integer.parseInt(br.readLine());
            data.answer = Integer.parseInt(br.readLine());
        }
        return data;
    }

    private static int[][] parseStr(String raw) {
        raw = raw.trim();
        if (raw.equals("[]") || raw.isEmpty()) {
            return new int[0][0];
        }

        raw = raw.substring(1, raw.length() - 1);
        String[] splitRaw = raw.split("\\],\\[");

        int[][] edges = new int[splitRaw.length][3];
        for (int i = 0; i < splitRaw.length; i++) {
            edges[i] = parseArr(splitRaw[i]);
        }
        return edges;
    }

    private static int[] parseArr(String str) {
        str = str.replaceAll("\\[|\\]", "");
        String[] split = str.split(",");
        return new int[]{Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2])};
    }
    public int shortestPath(int n, int[][] edges, String labels, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
        }
        int[][] dist = new int[n][k + 1];
        for (int[] dd : dist) Arrays.fill(dd, Integer.MAX_VALUE);
        dist[0][1] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{0, 0, 1}); // {node, distance, consec}
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0], d = cur[1], c = cur[2];
            if(dist[node][c] < d) continue;
            for (int[] edge : adj.get(node)) {
                int next = edge[0], nd = d + edge[1];
                int nc = labels.charAt(node) == labels.charAt(next) ? c + 1 : 1;
                if (nc <= k && nd < dist[next][nc]) {
                    dist[next][nc] = nd;
                    pq.add(new int[]{next, nd, nc});
                }
            }
        }
        int answer = Integer.MAX_VALUE;
        for (int i = 1; i <= k; i++) answer = Math.min(answer, dist[n - 1][i]);
        return answer == Integer.MAX_VALUE ? -1 : answer;
    }
}

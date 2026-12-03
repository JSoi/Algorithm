package com.soi.leetcode;

import java.util.*;

/**
 * <a href="https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies">sort-items-by-groups-respecting-dependencies</a>
 */
public class LC_sort_items_by_groups_respecting_dependencies {
    public static void main(String[] args) {
        int n = 8;
        int m = 2;
        int[] group = new int[]{-1, -1, 1, 0, 0, 1, 0, -1};
//        List<List<Integer>> beforeItems = new ArrayList<>(Arrays.asList(new ArrayList<Integer>(), new ArrayList<Integer>(Arrays.asList(6)), new ArrayList<Integer>(Arrays.asList(5)), new ArrayList<Integer>(Arrays.asList(6)), new ArrayList<Integer>(Arrays.asList(3, 6)), new ArrayList<Integer>(), new ArrayList<Integer>(), new ArrayList<Integer>()));
        List<List<Integer>> beforeItems = new ArrayList<>(Arrays.asList(
                new ArrayList<>(),
                new ArrayList<>(List.of(6)),
                new ArrayList<>(List.of(5)),
                new ArrayList<>(List.of(6)),
                new ArrayList<>(Arrays.asList(3, 6)),
                new ArrayList<>(),
                new ArrayList<>(List.of(4)),
                new ArrayList<>()
        ));
        LC_sort_items_by_groups_respecting_dependencies solution = new LC_sort_items_by_groups_respecting_dependencies();
        int[] result = solution.sortItems(n, m, group, beforeItems);
        System.out.println(Arrays.toString(result)); // Output: [6, 3, 4, 1, 5, 2, 0, 7]

    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        List<Set<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new HashSet<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[groupCount];
        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                if (itemGraph.get(prev).add(curr)) {
                    itemInDegree[curr]++;
                }
                int prevGroup = group[prev];
                int currGroup = group[curr];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree, groupCount);
        if (groupOrder.size() < groupCount) {
            return new int[0];
        }
        List<Integer> itemOrder = topoSort(itemGraph, itemInDegree, n);
        if (itemOrder.size() < n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> orderedGroupItems = new HashMap<>();
        for (int item : itemOrder) {
            orderedGroupItems
                    .computeIfAbsent(group[item], k -> new ArrayList<>())
                    .add(item);
        }

        int[] answer = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> itemsInGroup = orderedGroupItems.get(g);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    answer[idx++] = item;
                }
            }
        }
        return answer;
    }

    private List<Integer> topoSort(List<Set<Integer>> graph, int[] inDegree, int size) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}

package com.soi.leetcode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * <a href="https://leetcode.com/problems/maximum-number-of-items-from-sale-ii">maximum-number-of-items-from-sale-ii</a>
 */
public class LC_maximum_number_of_items_from_sale_ii {
    public static void main(String[] args) {
        LC_maximum_number_of_items_from_sale_ii problem = new LC_maximum_number_of_items_from_sale_ii();
        int[][] items = new int[][]{{2, 8}, {1, 10}, {6, 6}, {4, 12}, {5, 20}, {5, 17}};
        int budget = 35;
        int result = problem.maximumSaleItems(items, budget); // 7
        System.out.println("result = " + result);
    }

    public int maximumSaleItems(int[][] items, int budget) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        int n = items.length;
        int minPrice = Arrays.stream(items).mapToInt(item -> item[1]).min().orElse(0);
        int[] factorCount = new int[n + 1]; // factor - item count
        for (int i = 0; i < n; i++) {
            int[] item = items[i];
            for (int f = 1; f * f <= item[0]; f++) {
                if (item[0] % f == 0) {
                    factorCount[f]++;
                    if (f != item[0] / f) factorCount[item[0] / f]++;
                }
            }
            if (item[1] < 2 * minPrice) {
                pq.offer(new int[]{item[0], item[1], i}); // {factor, price, idx}
            }

        }
        int answer = 0;
        while (!pq.isEmpty() && pq.peek()[1] <= budget) {
            int[] latest = pq.poll();
            int factor = latest[0];
            int price = latest[1];
            if (price >= minPrice * 2) break;
            int count = factorCount[factor] - 1; // except itself
            int actualCount = Math.min(count, budget / price);
            answer += actualCount * 2;
            budget -= actualCount * price;
        }
        answer += budget / minPrice;
        return answer;
    }
}

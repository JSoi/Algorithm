package com.soi.leetcode;

import java.util.PriorityQueue;

/**
 * <a href="https://leetcode.com/problems/maximum-number-of-items-from-sale-ii">maximum-number-of-items-from-sale-ii</a>
 */
public class LC_maximum_number_of_items_from_sale_ii {
    public int maximumSaleItems(int[][] items, int budget) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(); // Min-heap based on price
        int n = items.length;
        int minPrice = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int[] item = items[i];
            minPrice = Math.min(minPrice, item[1]);
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % item[0] == 0) {
                    pq.offer(item[1]);
                }
            }
        }
        int answer = 0;
        while (!pq.isEmpty() && pq.peek() <= budget) {
            if (pq.peek() >= minPrice * 2) {
                break;
            }
            int latest = pq.poll();
            answer += 2;
            budget -= latest;
        }
        answer += (budget / minPrice);
        return answer;
    }
}

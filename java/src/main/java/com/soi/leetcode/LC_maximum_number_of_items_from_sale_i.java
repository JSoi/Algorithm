package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/maximum-number-of-items-from-sale-i">maximum-number-of-items-from-sale-i</a>
 */
public class LC_maximum_number_of_items_from_sale_i {
    public static void main(String[] args) {
        int[][] items = new int[][]{{6, 2}, {2, 6}, {3, 4}};
        int budget = 9;
        LC_maximum_number_of_items_from_sale_i solution = new LC_maximum_number_of_items_from_sale_i();
        int result = solution.maximumSaleItems(items, budget);
        System.out.println(result); // Output: 3
    }

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] count = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % items[i][0] == 0) {
                    count[i]++;
                }
            }
        }
        int[] dp = new int[budget + 1];
        for (int i = 0; i < n; i++) {
            int price = items[i][1];
            if (price > budget) continue;
            int firstGain = 1 + count[i];
            for (int c = budget; c >= price; c--) {
                dp[c] = Math.max(dp[c], dp[c - price] + firstGain);
            }
            for (int c = price; c <= budget; c++) {
                dp[c] = Math.max(dp[c], dp[c - price] + 1);
            }
        }

        return dp[budget];
    }
}

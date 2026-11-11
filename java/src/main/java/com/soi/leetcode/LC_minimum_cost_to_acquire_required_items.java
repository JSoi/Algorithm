package com.soi.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/minimum-cost-to-acquire-required-items">minimum-cost-to-acquire-required-items</a>
 */
public class LC_minimum_cost_to_acquire_required_items {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        int bothDist = 0;
        if (cost1 + cost2 >= costBoth) {
            bothDist = Math.min(need1, need2);
        }
        need1 -= bothDist;
        need2 -= bothDist;

        return (long) costBoth * bothDist
                + (long) Math.min(cost1, costBoth) * need1
                + (long) Math.min(cost2, costBoth) * need2;
    }
}

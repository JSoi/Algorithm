package com.soi.leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * <a href="https://leetcode.com/problems/apply-discount-every-n-orders">apply-discount-every-n-orders</a>
 */
public class LC_apply_discount_every_n_orders {
    private static class Cashier {
        private int customerCount = 0;
        private final int n, discount;
        private final Map<Integer, Integer> priceMap;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            this.priceMap = new HashMap<>();
            for (int i = 0; i < products.length; i++) {
                priceMap.put(products[i], prices[i]);
            }
        }

        public double getBill(int[] product, int[] amount) {
            this.customerCount++;
            long prices = 0;
            for (int i = 0; i < product.length; i++) {
                prices += priceMap.get(product[i]) * amount[i];
            }
            return (double) (prices * (100 + getDiscount())) / 10000;
        }

        private int getDiscount() {
            if (this.customerCount % n == 0)
                return discount;
            else
                return 0;
        }
    }
}

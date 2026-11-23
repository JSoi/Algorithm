package com.soi.leetcode;

import java.util.ArrayList;
import java.util.List;

/**
* <a href="https://leetcode.com/problems/product-of-the-last-k-numbers">product-of-the-last-k-numbers</a>
*/
public class LC_product_of_the_last_k_numbers {
    private final List<Integer> products;

    public LC_product_of_the_last_k_numbers() {
        this.products = new ArrayList<>();
    }

    public void add(int num) {
        if (num == 0) {
            products.clear();
        } else {
            products.add((products.isEmpty() ? 1 : products.getLast()) * num);
        }
    }

    public int getProduct(int k) {
        int n = products.size();
        if (k > n)
            return 0;
        return products.get(n - 1) / (n == k ? 1 : products.get(n - k - 1));
    }
}

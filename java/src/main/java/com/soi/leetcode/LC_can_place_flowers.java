package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/can-place-flowers">can-place-flowers</a>
 */
public class LC_can_place_flowers {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int len = flowerbed.length;
        if (n == 0)
            return true;
        for (int i = 0; i < len; i++) {
            if (flowerbed[i] == 1)
                continue;
            if ((i == 0 || flowerbed[i - 1] == 0) && (i == len - 1 || i + 1 < len && flowerbed[i + 1] == 0)) {
                flowerbed[i] = 1;
                n--;
            }
            if (n == 0) return true;
        }
        return n <= 0;
    }
}

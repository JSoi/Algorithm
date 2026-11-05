package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/find-the-distance-value-between-two-arrays">find-the-distance-value-between-two-arrays</a>
 */
public class LC_find_the_distance_value_between_two_arrays {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int count = 0;
        for (int a1 : arr1) {
            for (int a2 : arr2) {
                if (Math.abs(a1 - a2) <= d) {
                    count++;
                    break;
                }
            }
        }
        return arr1.length - count;
    }
}

package com.soi.leetcode;

import java.util.HashMap;
import java.util.Map;

/**
* <a href="https://leetcode.com/problems/replace-elements-in-an-array">replace-elements-in-an-array</a>
*/
public class LC_replace_elements_in_an_array {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> keyToIdx = new HashMap<>();
        for(int i = 0 ; i < nums.length; i++) {
            keyToIdx.put(nums[i], i);
        }
        for(int[] ops : operations) {
            int idx = keyToIdx.get(ops[0]);
            nums[idx] = ops[1];
            keyToIdx.remove(ops[0]);
            keyToIdx.put(ops[1], idx);
        }
        return nums;
    }
}

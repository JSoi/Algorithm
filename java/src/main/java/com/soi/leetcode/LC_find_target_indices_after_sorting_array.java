package com.soi.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <a href="https://leetcode.com/problems/find-target-indices-after-sorting-array">find-target-indices-after-sorting-array</a>
 */
public class LC_find_target_indices_after_sorting_array {
    public List<Integer> targetIndices(int[] nums, int target) {
        List<Integer> answer = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                answer.add(i);
            }
        }
        return answer;
    }
}

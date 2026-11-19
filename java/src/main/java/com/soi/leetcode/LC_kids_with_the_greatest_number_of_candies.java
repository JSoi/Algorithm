package com.soi.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
* <a href="https://leetcode.com/problems/kids-with-the-greatest-number-of-candies">kids-with-the-greatest-number-of-candies</a>
*/
public class LC_kids_with_the_greatest_number_of_candies {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = Arrays.stream(candies).max().orElse(0);
        List<Boolean> result = new ArrayList<>();
        for (int candy : candies) {
            result.add(candy + extraCandies >= max);
        }
        return result;
    }
}

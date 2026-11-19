package com.soi.leetcode;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
* <a href="https://leetcode.com/problems/reverse-vowels-of-a-string">reverse-vowels-of-a-string</a>
*/
public class LC_reverse_vowels_of_a_string {
    private static final Set<Character> vowelSet = Set.of('a','e','i','o','u');
    public String reverseVowels(String s) {
        List<Character> vowels = new ArrayList<>();
        char[] chars = s.toCharArray();
        for (char c : chars){
            if(vowelSet.contains(Character.toLowerCase(c))) {
                vowels.add(0, c);
            }
        }
        int idx = 0;
        for(int i = 0 ; i < chars.length; i++) {
            if(vowelSet.contains(Character.toLowerCase(s.charAt(i)))) {
                chars[i] = vowels.get(idx++);
            }
        }
        return String.valueOf(chars);
    }
}

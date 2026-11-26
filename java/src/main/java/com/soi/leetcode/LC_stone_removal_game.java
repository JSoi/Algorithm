package com.soi.leetcode;

/**
* <a href="https://leetcode.com/problems/stone-removal-game">stone-removal-game</a>
*/
public class LC_stone_removal_game {
    public boolean canAliceWin(int n) {
        int offset = 10;
        boolean isAlice = true;
        while (true) {
            n -= offset;
            if (n < 0)
                return !isAlice;
            offset--;
            isAlice = !isAlice;
        }
    }
}

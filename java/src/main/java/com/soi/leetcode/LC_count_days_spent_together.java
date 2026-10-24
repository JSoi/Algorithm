package com.soi.leetcode;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * <a href="https://leetcode.com/problems/count-days-spent-together">count-days-spent-together</a>
 */
public class LC_count_days_spent_together {
    public static void main(String[] args) {
        LC_count_days_spent_together test = new LC_count_days_spent_together();
        System.out.println(test.countDaysTogether("08-15", "08-18", "08-16", "08-19")); // 3
        System.out.println(test.countDaysTogether("10-01", "10-31", "11-01", "12-31")); // 0
    }
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        LocalDate arriveA = fromString(arriveAlice);
        LocalDate leaveA = fromString(leaveAlice);
        LocalDate arriveB = fromString(arriveBob);
        LocalDate leaveB = fromString(leaveBob);
        if (leaveA.isBefore(arriveB) || arriveA.isAfter(leaveB)) {
            return 0;
        }
        LocalDate start = arriveA.isAfter(arriveB) ? arriveA : arriveB;
        LocalDate end = leaveA.isBefore(leaveB) ? leaveA : leaveB;
        return (int) ChronoUnit.DAYS.between(start, end) + 1;
    }

    private LocalDate fromString(String date) {
        return LocalDate.parse("2025-" + date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }
}

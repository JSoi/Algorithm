package com.soi.leetcode;

import java.time.LocalDate;

/**
 * <a href="https://leetcode.com/problems/number-of-days-between-two-dates/">number-of-days-between-two-dates</a>
 */
public class LC_number_of_days_between_two_dates {
    public static void main(String[] args) {
        String date1 = "2020-01-15";
        String date2 = "2019-12-31";
        LC_number_of_days_between_two_dates solution = new LC_number_of_days_between_two_dates();
        System.out.println(solution.daysBetweenDates(date1, date2)); // Output: 15
    }
    public int daysBetweenDates(String date1, String date2) {
        LocalDate d1 = LocalDate.parse(date1);
        LocalDate d2 = LocalDate.parse(date2);
        return Math.abs((int) d1.toEpochDay() - (int) d2.toEpochDay());
    }
}

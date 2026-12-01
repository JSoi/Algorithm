package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/ugly-number-iii">ugly-number-iii</a>
 */
public class LC_ugly_number_iii {
    public static void main(String[] args) {
        LC_ugly_number_iii problem = new LC_ugly_number_iii();
        int n = 3, a = 2, b = 3, c = 5;
        int result = problem.nthUglyNumber(n, a, b, c);
        System.out.println("result = " + result);
    }

    private long lcm, a, b, c;
    private long[] lcms;

    public int nthUglyNumber(int n, int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.lcms = new long[]{lcm(a, b), lcm(a, c), lcm(b, c)};
        this.lcm = lcm(lcms[0], c);

        long left = 1;
        long right = 2_000_000_000;

        while (left < right) {
            long mid = left + (right - left) / 2;
            if (count(mid) >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return (int) left;
    }

    long count(long curr) {
        long count = 0;
        count += curr / a;
        count += curr / b;
        count += curr / c;
        for (long l : lcms) {
            count -= curr / l;
        }
        count += curr / lcm;
        return count;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}

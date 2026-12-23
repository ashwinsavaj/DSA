package ashwin.dsa.p09.binarySearch;

/**
 *
 * https://leetcode.com/problems/sqrtx/description/
 *
 *
 * Given a non-negative integer x, return the square root of x rounded down to the nearest integer. The returned integer should be non-negative as well.
 *
 * You must not use any built-in exponent function or operator.
 *
 * For example, do not use pow(x, 0.5) in c++ or x ** 0.5 in python.
 *
 * Input: x = 4
 * Output: 2
 * Explanation: The square root of 4 is 2, so we return 2.
 *
 * Input: x = 8
 * Output: 2
 * Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.
 * **/
public class P17_SquareRoot {
    public static void main(String[] args) {
        int x = 8;
        System.out.println(mySqrt1(x));
        System.out.println(mySqrt2(x));
    }
    // time = O(root n) ; space = O(1);
    public static int mySqrt1(int x) {
        long answer = 0;

        for (long idx = 1; idx <= x; idx++) {
            if (idx * idx <= x) {
                answer = idx;
            } else
                break;
        }
        return (int) answer;
    }

    // method: 2
    public static int mySqrt2(int x) {
        long left = 0, right = x;

        while (left <= right) {
            long mid = left + (right - left) / 2;

            if (mid * mid <= x) {
                // true region
                left = mid + 1;
            } else {
                // false region
                right = mid - 1;
            }
        }

        return (int) right;
    }
}

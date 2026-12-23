
package ashwin.dsa.p09.binarySearch;

/**
 *
 * https://leetcode.com/problems/valid-perfect-square/description/
 *
 * Given a positive integer num, return true if num is a perfect square
 * or false otherwise.
 *
 * A perfect square is an integer that is the square of an integer.
 * In other words, it is the product of some integer with itself.
 *
 * You must not use any built-in library function, such as sqrt.
 *
 * Example 1:
 * Input: num = 16
 * Output: true
 * Explanation: We return true because 4 * 4 = 16 and 4 is an integer.
 *
 * Example 2:
 * Input: num = 14
 * Output: false
 * Explanation: We return false because 3.742 * 3.742 = 14
 * and 3.742 is not an integer.
 *
 * Constraints:
 * 1 <= num <= 2^31 - 1
 *
 */

public class P18_ValidPerfectSquare {

    public static void main(String[] args) {

        int num1 = 16;
        int num2 = 14;
        int num3 = 1;
        int num4 = 2147395600;

        System.out.println(isPerfectSquare(num1)); // true
        System.out.println(isPerfectSquare(num2)); // false
        System.out.println(isPerfectSquare(num3)); // true
        System.out.println(isPerfectSquare(num4)); // true
    }

    // Time Complexity: O(log n)
    // Space Complexity: O(1)
    public static boolean isPerfectSquare(int num) {

        int sqrt = mySqrt(num);

        return sqrt * sqrt == num;
    }

    // Binary Search
    // Time Complexity: O(log n)
    // Space Complexity: O(1)
    public static int mySqrt(int x) {

        long left = 0, right = x;

        while (left <= right) {

            long mid = left + (right - left) / 2;

            if (mid * mid <= x) {

                // True region
                left = mid + 1;

            } else {

                // False region
                right = mid - 1;
            }
        }

        return (int) right;
    }
}

package ashwin.dsa.p02.digit;

/**
 * https://leetcode.com/problems/a-number-after-a-double-reversal/
 *
 * Reversing an integer means to reverse all its digits.
 *
 * For example, reversing 2021 gives 1202. Reversing 12300 gives 321 as the leading zeros are not retained.
 * Given an integer num, reverse num to get reversed1, then reverse reversed1 to get reversed2. Return true if reversed2 equals num. Otherwise return false.
 *
 * Input: num = 526
 * Output: true
 * Explanation: Reverse num to get 625, then reverse 625 to get 526, which equals num.
 *
 * Input: num = 1800
 * Output: false
 * Explanation: Reverse num to get 81, then reverse 81 to get 18, which does not equal num.
 **/
public class P05_IS_Same_After_Reversal {
    public static void main(String[] args) {
        int num = 526;
        boolean result = isSameAfterReversals(num);
        System.out.println(result);
    }

    public static boolean isSameAfterReversals(int num) {
        int result1 = reverse(num);
        int result2 = reverse(result1);

        if (num == result2) {
            return true;
        }
        return false;

    }

    public static int reverse(int n) {
        int result = 0;
        while (n != 0) {
            int lastDigit = n % 10;
            result = result * 10 + lastDigit;
            n = n / 10;
        }
        return result;
    }
}

package ashwin.dsa.p02.digit;

/**
 * https://leetcode.com/problems/reverse-integer/description/
 *
 * Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.
 *
 * Assume the environment does not allow you to store 64-bit integers (signed or unsigned).
 *
 *
 * Input: x = 123
 * Output: 321
 * **/
public class P04_Reverse_Integer {
    public static void main(String[] args) {
        int result = 0;
        int n = 1023456789;
        while (n != 0) {
            int lastDigit = n % 10;
            int tempResult = (result * 10) + lastDigit;
            if (tempResult / 10 != result) {
                //integer overflow
                System.out.println(0);
            }
            result = tempResult;
            n /= 10;
        }
       System.out.println(result);
    }
}

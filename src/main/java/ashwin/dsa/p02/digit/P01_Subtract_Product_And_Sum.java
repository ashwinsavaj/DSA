package ashwin.dsa.p02.digit;

/**
 * https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/description/
 *
 * Given an integer number n, return the difference between the product of its digits and the sum of its digits.
 *
 * Input: n = 234
 * Output: 15
 * Explanation:
 * Product of digits = 2 * 3 * 4 = 24
 * Sum of digits = 2 + 3 + 4 = 9
 * Result = 24 - 9 = 15
 *
 **/
public class P01_Subtract_Product_And_Sum {
    public static void main(String[] args) {
        int n = 234;

        int product = 1;
        int sum = 0;
        while (n != 0) {
            int lastDigit = n % 10;
            product = product * lastDigit;
            sum = sum + lastDigit;
            n /= 10;
        }
        System.out.println(product - sum);
    }
}

package ashwin.dsa.p02.digit;

/**
 * https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/description/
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

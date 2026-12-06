package ashwin.dsa.p02.digit;

/**
 * https://leetcode.com/problems/a-number-after-a-double-reversal/
 *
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

package ashwin.dsa.p02.digit;

/**
 * https://leetcode.com/problems/reverse-integer/description/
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

package ashwin.dsa.p01.forloop;

/**
 * https://leetcode.com/problems/power-of-two/
 *
 *
 **/
public class P10_PowerOfTwo {

    public static void main(String[] args) {
        System.out.println(isPowerOfTwo(64));
    }

    public static boolean isPowerOfTwo(int n) {
        long power = 1;

        while (power < n) {
            power = power * 2;
        }
        return (power == n);
    }
}

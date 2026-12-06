package ashwin.dsa.p01.forloop;

/**
 * https://leetcode.com/problems/n-th-tribonacci-number/description/
 *
 **/
public class P09_Tribonacci {
    public static void main(String[] args) {
        int result = tribonacci(5);
        System.out.println(result);
    }

    public static int tribonacci(int n) {
        int a = 0;
        int b = 1;
        int c = 1;
        int d = 1;

        if (n == 0) return 0;
        if (n == 1) return 1;

        for (int i = 3; i <= n; i++) {
            d = a + b + c;
            a = b;
            b = c;
            c = d;
        }
        return d;
    }
}

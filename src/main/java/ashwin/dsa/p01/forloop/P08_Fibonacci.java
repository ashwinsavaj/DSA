package ashwin.dsa.p01.forloop;

/**
 * https://leetcode.com/problems/fibonacci-number/
 * **/
public class P08_Fibonacci {
    public static void main(String[] args) {
       int result =  fib(10);
       System.out.println(result);
    }

    public static int fib(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        int a = 0;
        int b = 1;

        int c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;

    }
}

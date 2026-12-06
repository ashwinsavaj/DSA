package ashwin.dsa.p01.forloop;

/**
 * https://www.geeksforgeeks.org/problems/factorial5739/1
 *
 **/
public class P07_Factorial {
    public static void main(String[] args) {
        int n = 10;
        int result = 1;
        for (int i = 1; i <= 10; i++) {
            result = result * i;
        }
        System.out.println(result);
    }
}

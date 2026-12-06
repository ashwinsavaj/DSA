package ashwin.dsa.p03.patterns;

/**
 * n * n rectangle patterns
 * if n value is 5 then output will be as below,
 * *****
 * *****
 * *****
 * *****
 * *****
 *
 **/
public class P02_Pattern2 {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

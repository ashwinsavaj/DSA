package ashwin.dsa.p03.patterns;

/**
 *  * ** *** ****
 * **/
public class P01_Pattern1 {
    public static void main(String[] args) {
        int n =4;

        for(int i =1; i<=n; i++){
            for(int j= 1; j<=i;j++){
                System.out.print("*");
            }
            System.out.print(" ");
        }
    }
}

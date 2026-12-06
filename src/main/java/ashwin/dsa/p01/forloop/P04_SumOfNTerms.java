package ashwin.dsa.p01.forloop;

/**
 * https://www.geeksforgeeks.org/problems/sum-of-first-n-terms5843/1
 * **/
public class P04_SumOfNTerms {
    public static void main(String[] args) {
        int n = 5;
        int sum = sumOfSeries(5);
        System.out.println(sum);
    }

   static int sumOfSeries(int n) {
        int sum  =0;
        for(int i = 1 ; i<=n ; i++){
            sum = sum + ( i*i*i);
        }
        return sum;

    }
}

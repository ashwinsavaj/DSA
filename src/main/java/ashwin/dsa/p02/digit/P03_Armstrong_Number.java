package ashwin.dsa.p02.digit;

/**
 * https://www.geeksforgeeks.org/problems/armstrong-numbers2727/1
 *
 * Given a positive integer n, determine whether it is an Armstrong number or not.
 *
 * An Armstrong number is a number where, sum of each digit raised to the power digit count, is equal to the original number.
 *
 * Input: n = 153
 * Output: true
 * Explanation: 13 + 53 + 33 = 153, which is equal to the original number.
 *
 * Input: n = 100
 * Output: false
 * Explanation: 13 + 03 + 03 = 1, which is not equal to 100.
 * **/
public class P03_Armstrong_Number {
    public static void main(String[] args) {
        int result =0;
        int n= 153;
        int copy1 = n;
        int copy2 = n;
        int count =0;
        while (copy1!=0){
            count++;
            copy1 = copy1/10;
        }
        while (n !=0){
            int lastDigit = n%10 ;
            result = result +
                    (int)Math.pow(lastDigit,count );
            n /=10;
        }

        if(result == copy2){
            System.out.println(true);
        }
        System.out.println(false);
    }
}

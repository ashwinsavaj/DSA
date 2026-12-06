package ashwin.dsa.p02.digit;

/**
 * https://www.geeksforgeeks.org/problems/armstrong-numbers2727/1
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

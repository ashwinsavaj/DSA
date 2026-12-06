package ashwin.dsa.p02.digit;

public class P02_DivisibleByDigits {
    public static void main(String[] args) {
        String s = "87545676";
        long n = Long.parseLong(s);
        long value = n;
        int count = 0;
        while (n != 0) {
            long lastDigit = n %10;
            if(lastDigit != 0 && value % lastDigit ==0 ){
                count++;
            }

            n /= 10;
        }

        System.out.println(count);
    }
}

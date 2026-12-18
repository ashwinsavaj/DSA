package ashwin.dsa.p02.digit;

public class P07_Rotate_Number_By_K {
    public static void main(String[] args) {
        int num = 1234567;
        int k = -1; // kth time rotate
        int copy = num;
        int d = 0; // count length of digit.
        while (copy != 0) {
            d++;
            copy /= 10;
        }

        if (k >= 0) {
            k = k % d;
        } else {
            k += d;
        }

        int a = num % (int) Math.pow(10, k);
        int b = num / (int) Math.pow(10, k);
        System.out.println( a * (int)Math.pow(10, d-k)+b);
    }
}

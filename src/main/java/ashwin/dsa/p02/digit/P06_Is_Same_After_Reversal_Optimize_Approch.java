package ashwin.dsa.p02.digit;

public class P06_Is_Same_After_Reversal_Optimize_Approch {
    public static void main(String[] args) {
        int n = 1230;
        if (n == 0) System.out.println(true);
        else if (n % 10 == 0)
            System.out.println(false); // if there is any trailing zeros at the end of the num then reverse result will be change
        else System.out.println(true);
    }
}

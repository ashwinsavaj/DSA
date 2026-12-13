package ashwin.dsa.p07.strings;

public class P06_SubstactOfTwoBigNumber {
    public static void main(String[] args) {
        String num1 = "150";
        String num2 = "70";
        String result = substractOfTwoNum(num1, num2);
        System.out.println(result);
    }

    public static String substractOfTwoNum(String num1, String num2) {

        StringBuilder res = new StringBuilder();

        int p1 = num1.length() - 1;
        int p2 = num2.length() - 1;

        int borrow = 0;

        while (p1 >= 0 || p2 >= 0 || borrow < 0) {

            int d1 = (p1 >= 0) ? num1.charAt(p1) - '0' : 0;
            int d2 = (p2 >= 0) ? num2.charAt(p2) - '0' : 0;

            int diff = d1 - d2 + borrow;

            if (diff < 0) {
                diff += 10;
                borrow = -1;
            } else {
                borrow = 0;
            }

            res.append(diff);

            p1--;
            p2--;
        }

        return res.reverse().toString();
    }
}

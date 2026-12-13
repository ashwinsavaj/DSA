package ashwin.dsa.p07.strings;

/**
 * https://leetcode.com/problems/add-strings/description/
 * **/
public class P05_AddStrings {
    public static void main(String[] args) {
        String num1 = "456";
        String num2 = "77";
        String result = addStrings(num1,num2);
        System.out.println(result);
    }

    public static String addStrings(String num1, String num2) {
        StringBuilder res = new StringBuilder();
        int p1 = num1.length() - 1;
        int p2 = num2.length() - 1;
        int carry = 0;

        while (p1 >= 0 || p2 >= 0 || carry > 0) {
            int d1 = (p1 >= 0) ? num1.charAt(p1) - '0' : 0;
            int d2 = (p2 >= 0) ? num2.charAt(p2) - '0' : 0;
            int sum = d1 + d2 + carry;
            carry = sum / 10;
            res.append(sum % 10);
            p1--;
            p2--;
        }
        return res.reverse().toString();
    }
}

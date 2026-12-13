package ashwin.dsa.p07.strings;

/**
 * https://www.geeksforgeeks.org/problems/run-length-encoding/1
 *
 **/
public class P11_RunlengthEncoding {
    public static void main(String[] args) {
        String s = "aaaabbbccc";
        System.out.println(encode(s));
    }

    public static String encode(String s) {

        int left = 0;
        int right = 0;
        StringBuilder build = new StringBuilder();
        while (left < s.length()) {
            char ch = s.charAt(left);
            int freq = 0;
            while (right < s.length() && s.charAt(right) == ch) {
                freq++;
                right++;
            }
            build.append(ch);
            build.append(freq);
            left = right;
        }

        return build.toString();

    }
}

package ashwin.dsa.p07.strings;

/**
 * https://leetcode.com/problems/is-subsequence/description/
 *
 **/
public class P13_IsSubsequence {
    public static void main(String[] args) {
        String s = "abc";
        String t = "ahbgdc";
        System.out.println(isSubsequence(s, t));
    }

    public static boolean isSubsequence(String s, String t) {
        int p1 = 0;
        int p2 = 0;

        while (p1 < s.length() && p2 < t.length()) {
            if (s.charAt(p1) == t.charAt(p2)) {
                p1++;
                p2++;

            } else {
                p2++;
            }
        }
        return (p1 == s.length());
    }
}

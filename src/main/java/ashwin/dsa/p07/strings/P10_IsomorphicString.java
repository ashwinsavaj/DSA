package ashwin.dsa.p07.strings;

/**
 * https://leetcode.com/problems/isomorphic-strings/description/
 *
 **/
public class P10_IsomorphicString {
    public static void main(String[] args) {
        String s = "paper";
        String t = "title";
        System.out.println(isIsomorphic(s, t));
    }

    public static boolean isIsomorphic(String s, String t) {
        return (mapOnetoOne(s, t) && mapOnetoOne(t, s));
    }

    public static boolean mapOnetoOne(String s1, String s2) {
        char[] map = new char[256];

        for (int i = 0; i < s1.length(); i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);
            if (map[c1] != '\u0000' && map[c1] != c2) {
                return false;
            }
            map[c1] = c2;
        }
        return true;
    }
}

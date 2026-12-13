package ashwin.dsa.p07.strings;

/***
 *
 * https://leetcode.com/problems/first-unique-character-in-a-string/description/
 * **/
public class P15_FirstUniqueCharacterInString {

    public static int firstUniqChar(String s) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (freq[c - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String s = "leetcode";
        System.out.println(firstUniqChar(s));
    }
}

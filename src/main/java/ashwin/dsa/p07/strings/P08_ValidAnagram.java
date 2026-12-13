package ashwin.dsa.p07.strings;

/**
 * https://leetcode.com/problems/valid-anagram/
 *
 **/
public class P08_ValidAnagram {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(isAnagram(s, t));
    }

    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        int[] freq1 = getFrequency(s);
        int[] freq2 = getFrequency(t);

        for (int idx = 0; idx < 26; idx++) {
            if (freq1[idx] != freq2[idx]) {
                return false;
            }
        }

        return true;

    }

    public static int[] getFrequency(String str) {
        int[] freq = new int[26];
        for (char ch : str.toCharArray()) {
            freq[ch - 'a']++;
        }
        return freq;
    }
}

package ashwin.dsa.p07.strings;

/***
 * https://www.geeksforgeeks.org/problems/repeated-character2058/1
 * **/
public class P16_FirstRepeatedCharacterInString {
    public static void main(String[] args) {
        String s = "geeksforgeeks";
        System.out.println(firstRep(s));
    }

    public static char firstRep(String s) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        for (char ch : s.toCharArray()) {
            if (freq[ch - 'a'] > 1) {
                return ch;
            }
        }
        return '#';
    }

    // Approach 2:

    /**
     * First unique character in string P15 cannot be solved using single loop since backtracking is not possible.
     *
     */
    public char firstRep2(String str) {
        int[] freq = new int[26];
        char repeating = '#';

        for (int idx = str.length() - 1; idx >= 0; idx--) {
            char ch = str.charAt(idx);
            freq[ch - 'a']++;
            if (freq[ch - 'a'] > 1) repeating = ch;
        }

        return repeating;
    }

}

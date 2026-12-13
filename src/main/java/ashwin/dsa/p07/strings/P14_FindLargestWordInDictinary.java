package ashwin.dsa.p07.strings;

import java.util.ArrayList;

/****
 * https://www.geeksforgeeks.org/problems/find-largest-word-in-dictionary2430/1
 *
 * https://leetcode.com/problems/longest-word-in-dictionary-through-deleting/
 * **/
public class P14_FindLargestWordInDictinary {
    public static void main(String[] args) {
        String s = "abpcplea";
        ArrayList<String> list = new ArrayList<>();
        list.add("ale");
        list.add("apple");
        list.add("monkey");
        list.add("plea");

        String response = findLongestWord(s, list);
        System.out.println(response);

    }

    public static String findLongestWord(String s, ArrayList<String> d) {

        String result = "";

        for (String word : d) {

            int p1 = 0;
            int p2 = 0;

            // Check whether word is a subsequence of s
            while (p1 < word.length() && p2 < s.length()) {

                if (word.charAt(p1) == s.charAt(p2)) {
                    p1++;
                    p2++;
                } else {
                    p2++;
                }
            }

            // All characters of word were matched
            if (p1 == word.length()) {

                if (word.length() > result.length() ||
                        (word.length() == result.length() &&
                                word.compareTo(result) < 0)) {

                    result = word;
                }
            }
        }

        return result;
    }
}

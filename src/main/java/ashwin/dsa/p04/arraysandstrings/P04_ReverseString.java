package ashwin.dsa.p04.arraysandstrings;

import java.util.Arrays;

/***
 * https://leetcode.com/problems/reverse-string/description
 *
 * Time complexity: O(N) Space complexity: O(1)
 */

public class P04_ReverseString {
    public static void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }

    }

    public static void main(String[] args) {
        char[] s = new char[]{'h', 'e', 'l', 'l', 'o'};
        reverseString(s);
        System.out.println(Arrays.toString(s));
    }
}

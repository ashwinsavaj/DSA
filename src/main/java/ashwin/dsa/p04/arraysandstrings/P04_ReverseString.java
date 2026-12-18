package ashwin.dsa.p04.arraysandstrings;

import java.util.Arrays;

/***
 * https://leetcode.com/problems/reverse-string/description
 *
 * Time complexity: O(N) Space complexity: O(1)
 *
 * Write a function that reverses a string. The input string is given as an array of characters s.
 *
 * You must do this by modifying the input array in-place with O(1) extra memory.
 *
 *Input: s = ["h","e","l","l","o"]
 * Output: ["o","l","l","e","h"]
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

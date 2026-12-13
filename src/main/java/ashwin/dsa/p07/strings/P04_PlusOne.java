package ashwin.dsa.p07.strings;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/plus-one/
 *
 ***/
public class P04_PlusOne {
    public static void main(String[] args) {
        int[] digits = new int[]{9, 9, 9, 9};
        int[] digits2 = new int[]{4, 7, 0, 6, 9, 9, 9};
        int[] result = plusOne(digits2);
        System.out.println(Arrays.toString(result));
    }

    public static int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] == 9) {
                digits[i] = 0;
            } else {
                digits[i]++;
                return digits;
            }
        }

        int[] newNumber = new int[digits.length + 1];
        newNumber[0] = 1;
        return newNumber;
    }
}

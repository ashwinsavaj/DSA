package ashwin.dsa.p04.arraysandstrings;

/**
 * https://leetcode.com/problems/plus-one/
 *
 **/
public class P09_PlusOne {
    public static void main(String[] args) {
        int[] digits = {1, 2, 3};
        int[] result = plusOne(digits);
        System.out.println(result);
    }

    public static int[] plusOne(int[] digits) {
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum = (sum * 10) + digits[i];
        }

        int resultInDigit = sum + 1;
        int[] result = new int[digits.length + 1];
        int counter = result.length - 1;
        while (resultInDigit != 0) {
            int reminder = resultInDigit % 10;
            result[counter] = reminder;
            resultInDigit /= 10;

        }
        return result;
    }
}

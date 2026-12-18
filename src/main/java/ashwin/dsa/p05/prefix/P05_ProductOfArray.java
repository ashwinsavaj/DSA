package ashwin.dsa.p05.prefix;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/product-of-array-except-self/description/
 *
 * Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].
 *
 * The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.
 *
 * You must write an algorithm that runs in O(n) time and without using the division operation.
 *
 * Input: nums = [1,2,3,4]
 * Output: [24,12,8,6]
 **/
public class P05_ProductOfArray {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4};
        int[] result = productExceptSelf(nums);
        System.out.println(Arrays.toString(result));
    }

    public static int[] productExceptSelf(int[] nums) {

        int[] prefix = getPrefix(nums);
        int[] suffix = getSuffix(nums);
        System.out.println(Arrays.toString(prefix));
        System.out.println(Arrays.toString(suffix));
        int[] result = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            int left = (i > 0) ? prefix[i - 1] : 1;
            int right = (i < nums.length - 1) ? suffix[i + 1] : 1;
            result[i] = left * right;
        }
        return result;

    }

    public static int[] getPrefix(int[] arr) {
        int[] result = new int[arr.length];

        result[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            result[i] = arr[i] * result[i - 1];
        }
        return result;
    }

    public static int[] getSuffix(int[] arr) {

        int[] result = new int[arr.length];

        result[arr.length - 1] = arr[arr.length - 1];
        for (int i = arr.length - 2; i >= 0; i--) {
            result[i] = result[i + 1] * arr[i];
        }
        return result;

    }
}

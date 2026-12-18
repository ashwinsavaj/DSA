package ashwin.dsa.p05.prefix;

import java.util.Arrays;
/**
 * https://leetcode.com/problems/running-sum-of-1d-array/description/
 *
 * Given an array nums. We define a running sum of an array as runningSum[i] = sum(nums[0]…nums[i]).
 *
 * Return the running sum of nums.
 *
 * Input: nums = [1,2,3,4]
 * Output: [1,3,6,10]
 * Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
 * **/
public class P01_Running_Sum {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4};
        int[] response = runningSum(arr);
        System.out.println(Arrays.toString(response));

        int[] suffixRes = suffix(arr);
        System.out.println(Arrays.toString(suffixRes));
    }

    //prefix
    public static int[] runningSum(int[] nums) {
        int[] result = new int[nums.length];
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            result[i]= sum;

        }
        return result;
    }

    //suffix

    public static int[] suffix(int[] nums) {
        int[] result = new int[nums.length];
        int sum = 0;
        for (int i = nums.length-1; i >= 0 ; i--) {
            sum = sum + nums[i];
            result[i]= sum;

        }
        return result;
    }
}

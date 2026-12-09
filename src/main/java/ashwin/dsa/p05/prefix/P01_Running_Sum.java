package ashwin.dsa.p05.prefix;

import java.util.Arrays;
/**
 * https://leetcode.com/problems/running-sum-of-1d-array/description/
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

package ashwin.dsa.p06.hashmap;

import java.util.Arrays;

/**
 *
 * https://leetcode.com/problems/set-mismatch/
 */
public class P07_SetMismatch {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 2, 4};
        int[] res = findErrorNums(nums);
        System.out.println(Arrays.toString(res));
    }

    public static int[] findErrorNums(int[] nums) {
        int n = nums.length;

        for (int idx = 0; idx < n; idx++) {
            int original = Math.abs(nums[idx] % (n + 1));
            nums[original - 1] += (n + 1);
        }

        int[] result = new int[2];

        for (int idx = 0; idx < n; idx++) {
            int freq = nums[idx] / (n + 1);
            if (freq > 1) result[0] = idx + 1;
            if (freq == 0) result[1] = idx + 1;
        }
        return result;
    }
}
package ashwin.dsa.p06.hashmap;

/**
 * https://leetcode.com/problems/missing-number/description/
 *
 *
 * Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing from the array.
 *
 *
 * nput: nums = [3,0,1]
 *
 * Output: 2
 *
 * Explanation:
 *
 * n = 3 since there are 3 numbers, so all numbers are in the range [0,3]. 2 is the missing number in the range since it does not appear in nums.
 **/
public class P03_MissingNumber {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 0, 1};
        int result1 = missingNumberApproch1(nums);
        int result2 = missingNumberApproch2(nums);
        System.out.println(result1);
        System.out.println(result2);
    }

    // APPROCH : 1
    public static int missingNumberApproch1(int[] nums) {
        int n = nums.length;

        int totalSum = n * (n + 1) / 2;

        for (int i = 0; i < nums.length; i++) {
            totalSum -= nums[i];
        }
        return totalSum;
    }

    //Approch 2
    public static int missingNumberApproch2(int[] nums) {
        int n = nums.length;

        // visited mark
        for (int idx = 0; idx < n; idx++) {
            int original = nums[idx] % (n + 1);
            if (original < n)
                nums[original] += (n + 1);
        }

        // find missing number
        for (int idx = 0; idx < n; idx++) {
            int freq = nums[idx] / (n + 1);
            if (freq == 0)
                return idx;
        }
        return n;
    }
}

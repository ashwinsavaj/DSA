package ashwin.dsa.p06.hashmap;

/**
 * https://leetcode.com/problems/find-the-duplicate-number/description/
 * **/
public class P04_FindDuplicateNumber {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 4, 2, 2};
        System.out.println(findDuplicate(nums));
    }

    public static int findDuplicate(int[] nums) {
        int n = nums.length;

        for (int idx = 0; idx < n; idx++) {
            int original = nums[idx] % (n + 1);
            nums[original] += (n + 1);
        }

        for (int idx = 0; idx < n; idx++) {
            int freq = nums[idx] / (n + 1);
            if (freq > 1) return idx;
        }
        return n;
    }
}

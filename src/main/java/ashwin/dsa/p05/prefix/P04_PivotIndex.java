package ashwin.dsa.p05.prefix;

/**
 *
 * https://leetcode.com/problems/find-pivot-index/description/
 *
 ***/
public class P04_PivotIndex {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 7, 3, 6, 5, 6};
        int resultIndex = pivotIndex(nums);
        System.out.println(resultIndex);
    }

    public static int pivotIndex(int[] nums) {
        int[] prefix = getPrefix(nums);
        int[] suffix = getSuffix(nums);

        for (int i = 0; i < nums.length; i++) {
            if (prefix[i] == suffix[i]) {
                return i;
            }
        }
        return -1;
    }

    public static int[] getPrefix(int[] nums) {
        int[] result = new int[nums.length];

        result[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            result[i] = result[i - 1] + nums[i];
        }

        return result;
    }

    public static int[] getSuffix(int[] nums) {
        int[] result = new int[nums.length];

        result[nums.length - 1] = nums[nums.length - 1];

        for (int i = nums.length - 2; i >= 0; i--) {
            result[i] = result[i + 1] + nums[i];
        }

        return result;
    }
}

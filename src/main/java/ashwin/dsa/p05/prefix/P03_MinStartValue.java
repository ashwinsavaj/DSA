package ashwin.dsa.p05.prefix;

/**
 * https://leetcode.com/problems/minimum-value-to-get-positive-step-by-step-sum/description/
 *
 **/
public class P03_MinStartValue {
    public static void main(String[] args) {
        int[] nums = new int[]{-3, 2, -3, 4, 2};
        int startPoint = minStartValue(nums);
        System.out.println(startPoint);
    }

    public static int minStartValue(int[] nums) {
        int sum = 1;
        int starting = 1;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];

            if (sum <= 0) {
                starting += 1 - sum;
                sum = 1;
            }

        }
        return starting;
    }
}

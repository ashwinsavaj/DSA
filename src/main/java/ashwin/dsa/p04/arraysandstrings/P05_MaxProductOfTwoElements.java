package ashwin.dsa.p04.arraysandstrings;

/**
 * https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/
 * Time complexity: O(N) Space complexity: O(1)
 *
 *
 **/
public class P05_MaxProductOfTwoElements {

    public static int maxProduct(int[] nums) {
        Integer firstLargest = Integer.MIN_VALUE;
        Integer secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = nums[i];
            } else if (nums[i] > secondLargest) {
                secondLargest = nums[i];
            }
        }
        return ((firstLargest - 1) * (secondLargest - 1));

    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 4, 5};
        int result = maxProduct(arr);
        System.out.println(result);
    }
}

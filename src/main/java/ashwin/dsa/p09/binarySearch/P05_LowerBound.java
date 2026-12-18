package ashwin.dsa.p09.binarySearch;

// https://leetcode.com/problems/search-insert-position/description/

// time = O(log n base 2) ; space = O(1);
public class P05_LowerBound {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 5, 6};
        int target = 5;
        int result = searchInsert(nums, target);
        System.out.println(result);
    }
    public  static int searchInsert(int[] nums, int target) {
        int left =0;
        int right = nums.length -1;

        while (left <= right) {
            int mid = left + (right - left)/2;
            if(nums[mid] == target){
                right = mid -1;
            } else if (nums[mid] < target){
                left = mid+1;
            } else {
                right = mid -1;
            }
        }
        return left;
    }
}

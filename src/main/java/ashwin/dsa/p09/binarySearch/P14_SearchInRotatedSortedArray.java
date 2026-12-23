package ashwin.dsa.p09.binarySearch;

/**
 * https://leetcode.com/problems/search-in-rotated-sorted-array/
 *
 * There is an integer array nums sorted in ascending order (with distinct values).
 *
 * Prior to being passed to your function, nums is possibly left rotated at an unknown index k (1 <= k < nums.length) such that the resulting array is [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]] (0-indexed). For example, [0,1,2,4,5,6,7] might be left rotated by 3 indices and become [4,5,6,7,0,1,2].
 *
 * Given the array nums after the possible rotation and an integer target, return the index of target if it is in nums, or -1 if it is not in nums.
 *
 * You must write an algorithm with O(log n) runtime complexity.
 *
 * Input: nums = [4,5,6,7,0,1,2], target = 0
 * Output: 4
 *
 * Input: nums = [4,5,6,7,0,1,2], target = 3
 * Output: -1
 * **/
public class P14_SearchInRotatedSortedArray {
    public static void main(String[] args) {
        int[] nums = new int[]{4, 5, 6, 7, 0, 1, 2};
        int target = 3;
        System.out.println(search(nums,target));

    }
    public static int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        if (nums[left] <= nums[right]) {
            // corner case: completely sorted (not rotated at all)
            return 0;
        }
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] >= nums[0]) {
                // greater region (unrotated)
                left = mid + 1;
            } else {
                // lesser region (rotated)
                right = mid - 1;
            }
        }
        return left;
    }

    public static int binarySearch(int[] nums, int target, int left, int right) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
                // discard left to mid region
            } else {
                right = mid - 1;
                // discard mid to right region
            }
        }
        return -1; // search unsuccessful
    }

    public static int search(int[] nums, int target) {
        int pivot = findMin(nums);

        if (pivot == 0) {
            return binarySearch(nums, target, 0, nums.length - 1);
        } else if (target < nums[0]) {
            return binarySearch(nums, target, pivot, nums.length - 1);
        } else {
            return binarySearch(nums, target, 0, pivot - 1);
        }
    }
}

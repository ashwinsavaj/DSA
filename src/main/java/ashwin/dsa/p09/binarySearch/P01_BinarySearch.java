package ashwin.dsa.p09.binarySearch;

// https://leetcode.com/problems/binary-search/

// time = O(log n)  ; space = O(1);

class P01_BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int target = 8;
        int index = search(arr,target);
        System.out.println(index);
    }
    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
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
}
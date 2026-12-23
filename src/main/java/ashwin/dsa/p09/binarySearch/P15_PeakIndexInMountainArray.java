package ashwin.dsa.p09.binarySearch;

/**
 * https://leetcode.com/problems/peak-index-in-a-mountain-array/description/
 *
 *  You are given an integer mountain array arr of length n where the values increase to a peak element and then decrease.
 *
 * Return the index of the peak element.
 *
 * Your task is to solve it in O(log(n)) time complexity.
 *
 * Input: arr = [0,1,0]
 * Output: 1
 *
 * Input: arr = [0,10,5,2]
 * Output: 1
 * **/
public class P15_PeakIndexInMountainArray {
    public static void main(String[] args) {
        int[] arr = new int[]{0, 2, 1, 0};
        System.out.println(peakIndexInMountainArray(arr));
    }
    public static int peakIndexInMountainArray(int[] arr) {
        int left = 1, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
                // peak (greater than both neighbours)
                return mid;
            } else if (arr[mid] > arr[mid - 1]) {
                // uphill
                left = mid + 1;
            } else {
                // downhill
                right = mid - 1;
            }
        }
        return -1;
    }
}

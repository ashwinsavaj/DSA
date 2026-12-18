package ashwin.dsa.p09.binarySearch;

/***
 * https://www.geeksforgeeks.org/problems/floor-in-a-sorted-array-1587115620/1
 *
 * time = O(log n base 2) ; space = O(1);
 * */
public class P06_FindFloor {
    public static void main(String[] args) {
        int[] arr = {1, 2, 8, 10, 10, 12, 19};
        int x =5;
        System.out.println(findFloor(arr,x));
    }
    public static int findFloor(int[] arr, int x) {
        // code here
        int left = 0;
        int right = arr.length - 1;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] <= x) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }
}

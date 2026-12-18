package ashwin.dsa.p09.binarySearch;


// https://www.codingninjas.com/studio/problems/ceiling-in-a-sorted-array_1825401

// time = O(log n base 2) ; space = O(1);
public class P07_CeilOrUpperBound {
    public static void main(String[] args) {
        int[] arr= {3, 4, 7, 8, 8, 10};
        int n= arr.length;
        int x= 5;
        int[] result = getFloorAndCeil(arr,n,x); // O/P : [4,7]
    }

    public static int[] getFloorAndCeil(int[] a, int n, int x) {
        int left = 0;
        int right = n - 1;
        int floor = -1;
        int ceil = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (a[mid] == x) {
                floor = a[mid];
                ceil = a[mid];
                break;
            } else if (a[mid] < x) {
                floor = a[mid];
                left = mid + 1;
            } else {
                ceil = a[mid];
                right = mid - 1;
            }
        }
        return new int[]{floor, ceil};
    }
}

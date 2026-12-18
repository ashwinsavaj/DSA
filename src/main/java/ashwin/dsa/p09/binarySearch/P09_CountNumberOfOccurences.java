package ashwin.dsa.p09.binarySearch;

/**
 * https://www.geeksforgeeks.org/problems/number-of-occurrence2259/1
 * <p>
 * time = O(log n base 2) ; space = O(1);
 *
 **/
public class P09_CountNumberOfOccurences {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 2, 2, 3};
        int target = 2;
        System.out.println(countFreq(arr, target)); // O/P : 4
    }

    static int countFreq(int[] arr, int target) {
        int fe = findFirst(arr, target);

        if (fe == -1) return 0;

        int le = findLast(arr, target);

        return le - fe + 1;


    }

    public static int findFirst(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int ans = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                ans = mid;
                right = mid - 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static int findLast(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int ans = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                ans = mid;
                left = mid + 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }
}

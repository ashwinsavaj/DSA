package ashwin.dsa.p04.arraysandstrings;

// https://leetcode.com/problems/valid-mountain-array/description/

// Time complexity: O(N) Space complexity: O(1)
public class P06_ValidMountain {
    public static void main(String[] args) {
        int[] arr = {0, 3, 2, 1};
        boolean result = validMountainArray(arr);
        System.out.println(result);
    }

    public static boolean validMountainArray(int[] arr) {
        if (arr.length < 3)
            return false;
        int idx = 0;

        //increasing elements
        while (idx + 1 < arr.length) {
            if (arr[idx] == arr[idx + 1]) {
                return false;
            } else if (arr[idx] > arr[idx + 1]) {
                break;
            }
            idx++;
        }

        if (idx == 0)  // no increasing part
            return false;
        if (idx == arr.length - 1) // no decreasing part
            return false;

        //decreasing elements
        while (idx + 1 < arr.length) {
            if (arr[idx] == arr[idx + 1]) {
                return false;
            } else if (arr[idx] < arr[idx + 1]) {
                break;
            }
            idx++;
        }
        return (idx == arr.length - 1);
    }
}

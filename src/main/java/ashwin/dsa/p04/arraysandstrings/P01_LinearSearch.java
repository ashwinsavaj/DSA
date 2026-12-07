package ashwin.dsa.p04.arraysandstrings;

public class P01_LinearSearch {
    public static void main(String[] args) {
        int[] arr = {5, 4, 6, 9, 7, 8, 10, 15, 20};
        int target = 15;
        int result = search(arr, arr.length, target);
        System.out.println(result);
    }

    static int search(int arr[], int N, int target) {
        for (int idx = 0; idx < arr.length; idx++) {
            if (arr[idx] == target) {
                return idx;
            }

        }
        return -1;

    }
}

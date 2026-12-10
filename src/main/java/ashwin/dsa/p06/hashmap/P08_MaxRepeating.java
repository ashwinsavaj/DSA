package ashwin.dsa.p06.hashmap;
/**
 *  https://www.geeksforgeeks.org/problems/maximum-repeating-number4858/1
 * **/
public class P08_MaxRepeating {

    public static void main(String[] args) {
        int k =2;
        int[] arr= {2, 2, 1, 2};
        System.out.println(maxRepeating(k,arr));
    }

    public static int maxRepeating(int k, int[] arr) {
        int n = arr.length;
        for (int i = 0; i < arr.length; i++) {
            int original = arr[i] % k;

            // Increase frequency of the original number by k.
            arr[original] += k;
        }

        int mostRepeating = 0, maxFreq = 0;
        for (int i = 0; i < arr.length; i++) {
            int freq = arr[i] / 10;
            if (freq > maxFreq) {
                mostRepeating = i;
                maxFreq = freq;
            }
        }
        return mostRepeating;
    }
}

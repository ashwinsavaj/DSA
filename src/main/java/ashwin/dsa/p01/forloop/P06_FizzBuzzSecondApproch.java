package ashwin.dsa.p01.forloop;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/fizz-buzz/
 *
 **/

public class P06_FizzBuzzSecondApproch {
    public static List<String> fizzBuzz(int n) {
        ArrayList<String> result = new ArrayList<>();
        int fizzCount = 0;
        int buzzCount = 0;
        for (int i = 1; i <= n; i++) {
            fizzCount++;
            buzzCount++;
            if (fizzCount == 3 && buzzCount == 5) {
                result.add("FizzBuzz");
                fizzCount = 0;
                buzzCount = 0;
            } else if (fizzCount == 3) {
                result.add("Fizz");
                fizzCount = 0;
            } else if (buzzCount == 5) {
                result.add("Buzz");
                buzzCount = 0;
            } else {
                result.add(String.valueOf(i));

            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<String> resultList = fizzBuzz(5);
        System.out.println(resultList);
    }
}

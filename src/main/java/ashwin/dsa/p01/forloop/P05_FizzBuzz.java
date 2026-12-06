package ashwin.dsa.p01.forloop;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/fizz-buzz/
 * **/
public class P05_FizzBuzz {
    public static List<String> fizzBuzz(int n) {
        ArrayList<String> result = new ArrayList<>();
        for(int i = 1; i<=n ; i++){
            if(i%3==0 && i%5==0) {
                result.add("FizzBuzz");
            } else if (i%3==0){
                result.add("Fizz");
            } else if (i%5==0){
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }
        return result;
    }
    public static void main(String[] args) {
       List<String> resultList =  fizzBuzz(5);
       System.out.println(resultList);
    }
}

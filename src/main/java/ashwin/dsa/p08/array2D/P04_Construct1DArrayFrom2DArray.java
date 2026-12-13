package ashwin.dsa.p08.array2D;

import java.util.Arrays;

public class P04_Construct1DArrayFrom2DArray {
    public static void main(String[] args) {
        int[][] arr = {{10,20,30,40}, {50,60,70,80},{90,100,110,120}};
        int[] result = new int[arr.length * arr[0].length];
        int i= 0;
        for(int row =0 ; row< arr.length;row++){
            for(int col =0; col < arr[row].length;col++){
                result[i]  = arr[row][col];
                i++;
            }
        }

        System.out.println(Arrays.toString(result));
    }
}

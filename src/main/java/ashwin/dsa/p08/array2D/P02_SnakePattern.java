package ashwin.dsa.p08.array2D;

import java.util.ArrayList;


/***
 * https://www.geeksforgeeks.org/problems/print-matrix-in-snake-pattern-1587115621/1
 * **/
public class P02_SnakePattern {
    public static void main(String[] args) {
        int[][] arr = {{45, 48, 54}, {21, 89, 87}, {70, 78, 15}};
        ArrayList<Integer> result = snakePattern(arr);
        System.out.println(result);
    }


    public static ArrayList<Integer> snakePattern(int matrix[][]) {
        ArrayList<Integer> res = new ArrayList<>();
        for (int row = 0; row < matrix.length; row++) {
            if (row % 2 == 0) {
                for (int col = 0; col < matrix[row].length; col++) {
                    res.add(matrix[row][col]);
                }
            } else {
                for (int col = matrix[row].length - 1; col >= 0; col--) {
                    res.add(matrix[row][col]);
                }
            }
        }
        return res;
    }
}

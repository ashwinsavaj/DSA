package ashwin.dsa.p08.array2D;

import java.util.ArrayList;

/***
 * https://www.geeksforgeeks.org/problems/multiply-2-matrices4144/1
 * **/
public class P07_MultiplyTwoMatrics {
    public static void main(String[] args) {
        int[][] mat1 = {
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
        };

        int[][] mat2 = {
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
        };
        int[][] c = new int[mat1.length][mat2[0].length];
        multiply1(mat1,mat2,c);
        ArrayList<ArrayList<Integer>> result =  multiply2(mat1,mat2);
        System.out.println(result);
    }


    //return  type change in both the method.
    public static void multiply1(int A[][], int B[][], int C[][]) {
        int r1 = A.length, c1 = A[0].length;
        int r2 = B.length, c2 = B[0].length;

        if (c1 != r2)
            return; // matrix multiplication not possible

        // resultant dimensions : (r1, c2)

        for (int row = 0; row < r1; row++) {
            for (int col = 0; col < c2; col++) {
                for (int k = 0; k < c1; k++) {
                    C[row][col] += A[row][k] * B[k][col];
                }
            }
        }
    }


    public static ArrayList<ArrayList<Integer>> multiply2(int[][] mat1, int[][] mat2) {
        // code here
        int r1 = mat1.length;
        int r2 = mat2.length;
        int c1 = mat1[0].length;
        int c2 = mat2[0].length;

        if (c1 != c2) return null;
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (int i = 0; i < r1; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < c2; j++) {
                int sum = 0;
                for (int k = 0; k < c1; k++) {
                    sum += mat1[i][k] * mat2[k][j];
                }

                row.add(sum);
            }
            result.add(row);
        }
        return result;
    }
}

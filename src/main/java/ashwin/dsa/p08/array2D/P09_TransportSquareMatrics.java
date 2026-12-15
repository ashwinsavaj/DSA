package ashwin.dsa.p08.array2D;

// https://practice.geeksforgeeks.org/problems/transpose-of-matrix-1587115621/1

// time = O(n^2)  ; space = O(1);
public class P09_TransportSquareMatrics {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("=========== BEFORE ==========");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[0].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }

        int[][] result = transpose(matrix, matrix.length);

        System.out.println("=========== AFTER ==========");
        for (int row = 0; row < result.length; row++) {
            for (int col = 0; col < result[0].length; col++) {
                System.out.print(result[row][col] + " ");
            }
            System.out.println();
        }
    }


    static int[][] transpose(int mat[][], int n) {
        for (int row = 0; row < n; row++) {
            for (int col = row; col < n; col++) {
                // Swapping values at (row, col) with (col, row)
                int temp = mat[row][col];
                mat[row][col] = mat[col][row];
                mat[col][row] = temp;
            }
        }
        return mat;
    }
}

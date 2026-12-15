package ashwin.dsa.p08.array2D;

// https://leetcode.com/problems/toeplitz-matrix/description/

// time = O(m * n) ; space = O(1);

public class P14_ToeplitzMatrix {
    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1, 2, 3, 4}, {5, 1, 2, 3}, {9, 5, 1, 2}};
        System.out.println(isToeplitzMatrix(matrix));
    }

    public static boolean isToeplitzMatrix(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        for(int d = 1 - n; d <=  m - 1; d++){
            int row = (d <= 0) ? 0 : d;
            int col = (d <= 0) ? -d : 0;
            int val = mat[row][col];

            while(row < m && col < n){
                if(mat[row][col] != val) return false;
                row++; col++;
            }
        }
        return true;
    }
}

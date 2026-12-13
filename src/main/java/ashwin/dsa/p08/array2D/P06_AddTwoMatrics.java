package ashwin.dsa.p08.array2D;

/**
 * https://www.geeksforgeeks.org/problems/addition-of-two-square-matrices4916/1
 * **/
public class P06_AddTwoMatrics {
    public static void main(String[] args) {
        int[][] a = {
                {1, 2},
                {3, 4}
        };

        int[][] b = {
                {4, 3},
                {2, 1}
        };
        addMat(a,b);

        for (int row = 0; row < a.length; row++) {
            for (int col = 0; col < a[row].length; col++) {
                System.out.print(a[row][col]+" ");
            }
            System.out.println();
        }

    }

    public static void addMat(int[][] a, int[][] b) {
        for (int row = 0; row < a.length; row++) {
            for (int col = 0; col < a[row].length; col++) {
                a[row][col] = a[row][col]+ b[row][col];
            }
        }
    }
}

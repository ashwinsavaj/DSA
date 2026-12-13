package ashwin.dsa.p08.array2D;

/**
 * https://www.geeksforgeeks.org/problems/identical-matrices1042/1
 *
 **/
public class P05_IdenticalMatrics {
    public static void main(String[] args) {
        int[][] mat1 = {
                {1, 2},
                {3, 4}
        };

        int[][] mat2 = {
                {1, 2},
                {3, 4}
        };

        System.out.println(identicalMat(mat1, mat2));

    }

    public static boolean identicalMat(int[][] mat1, int[][] mat2) {

        if (mat1.length != mat2.length) {
            return false;
        }

        if (mat1[0].length != mat2[0].length) {
            return false;
        }

        for (int row = 0; row < mat1.length; row++) {
            for (int col = 0; col < mat1[row].length; col++) {
                if (mat1[row][col] != mat2[row][col]) {
                    return false;
                }
            }
        }

        return true;
    }
}

package ashwin.dsa.p08.array2D;

public class P01_Printing2DArray {
    public static void main(String[] args) {
        int rows = 6;
        int cols =5;

        int[][] mat = new int[6][5];
        for (int row = 0; row< rows; row++){
            for(int col = 0; col < cols ;col++){
                mat[row][col] = row *10 + col;
            }
        }

        for (int row = 0; row< rows; row++){
            for(int col = 0; col < cols ;col++){
                System.out.print(mat[row][col] +" ");
            }
            System.out.println();
        }

    }
}

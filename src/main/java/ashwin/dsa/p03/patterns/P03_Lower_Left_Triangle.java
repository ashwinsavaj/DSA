package ashwin.dsa.p03.patterns;

public class P03_Lower_Left_Triangle {

    public static void main(String[] args) {
        int n = 5;
        for (int rows = 1; rows <= n; rows++) {
            for (int cols= 1; cols <= rows; cols++) {
                if(rows >= cols){
                    System.out.print("* ");
                }
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

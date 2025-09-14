import java.util.Scanner;

public class PascalsTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int rows = scanner.nextInt();

        int[][] triangle = new int[rows][];
        for(int i=0; i<rows; i++) {
//           Initializing the row
            triangle[i] = new int[i+1];
            triangle[i][0] = 1;
            triangle[i][i] = 1;

//           Filling the inner elements
            for(int j=1; j<i; j++) {
                triangle[i][j] = triangle[i-1][j-1] + triangle[i-1][j];
            }
        }
//        Display the triangle
        for(int i=0; i<rows; i++) {
//        printing leading spaces
            for(int space=0; space<rows-i-1; space++) {
                System.out.print(" ");
            }
            for(int j=0; j<=i; j++) {
                System.out.print(triangle[i][j] + " ");
            }
            System.out.println();
        }
    }
}

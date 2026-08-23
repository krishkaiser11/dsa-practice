import java.util.*;

public class Transpose_Matrix {

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of row");
        int row = sc.nextInt();
        System.out.println("Enter the no. of column");
        int col = sc.nextInt();

        if (row <= 0 || col <= 0) {
            System.out.println("Invalid input: Rows and columns must be positive integers.");
            return; // Exit the program if input is invalid
        }

        int matrix[][] = new int[row][col];
        System.out.println("Enter the elements of the matrix");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Original Matrix :");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

        int transpose[][] = new int[col][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        System.out.println("Transpose of the original matrix is : ");
        for (int i = 0; i < col; i++)   // Corrected loop bounds
        {
            for (int j = 0; j < row; j++)  // Corrected loop bounds
            {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
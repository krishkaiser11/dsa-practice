import java.util.*;
public class Sum_2nd_row
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no. of row");
        int row=sc.nextInt();
        System.out.println("Enter the no. of column");
        int col=sc.nextInt();

        if (row <= 0 || col <= 0) {
            System.out.println("Invalid input: Rows and columns must be positive integers.");
            return; // Exit the program if input is invalid
        }

        if (row < 2) {
            System.out.println("Error: The matrix does not have a second row.");
            return;
        }

        int matrix[][]=new int[row][col];
        System.out.println("Enter the elements of the matrix");
        for(int i=0; i<row; i++)
        {
            for(int j=0; j<col; j++)
            {
                matrix[i][j]=sc.nextInt();
            }
        }

        int sum=0;
        // Calculate the sum of elements in the second row (index 1)
        for(int j = 0; j < matrix[0].length; j++)
        {
            sum+=matrix[1][j];
        }

        System.out.println("Sum of elements in the second row = "+ sum);
        sc.close();
    }
}

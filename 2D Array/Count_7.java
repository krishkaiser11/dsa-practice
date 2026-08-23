import java.util.*;
public class Count_7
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

        int matrix[][]=new int[row][col];
        System.out.println("Enter the elements of the matrix");
        for(int i=0; i<row; i++)
        {
            for(int j=0; j<col; j++)
            {
                matrix[i][j]=sc.nextInt();
            }
        }
        int count =0;
        for(int i=0; i<row; i++) {
            for (int j = 0; j < col; j++) {
                if(matrix[i][j]==7)
                {
                    count+=1;
                }
            }
        }
        System.out.println("Count of 7 in the matrix = "+ count);
    }
}

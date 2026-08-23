import java.util.*;
public class Spiral_Matrix
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the rows ");
        int r=sc.nextInt();
        System.out.println("Enter the columns");
        int c=sc.nextInt();
        int matrix[][]=new int[r][c];
        System.out.println("Enter the elements of the matrix ");
        for (int i=0; i<r; i++)
        {
            for(int j=0; j<c; j++)
            {
                matrix[i][j]=sc.nextInt();
            }
        }
        System.out.println("Matrix : ");
        for (int i=0; i<r; i++)
        {
            for(int j=0; j<c; j++)
            {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        int startRow=0;
        int endRow=matrix.length-1;
        int startCol=0;
        int endCol=matrix[0].length-1;

        while(startRow<=endRow && startCol <=endCol)
        {
            //top
            for(int j=startCol; j<=endCol; j++)
            {
                System.out.print(matrix[startRow][j]+ " ");
            }
            //right
            for(int i=startRow+1; i<=endRow; i++)
            {
                System.out.print(matrix[i][endCol]+ " ");
            }
            //bottom
            for(int j=endCol-1; j>=startCol; j--)
            {
                System.out.print(matrix[endRow][j]+ " ");
            }
            //left
            for(int i=endRow-1; i>=startRow+1; i--)
            {
                System.out.print(matrix[i][startCol]+ " ");
            }

            startRow++;
            endRow--;
            startCol++;
            endCol--;
        }
    }
}

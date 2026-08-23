import java.util.*;
public class Creation_2D
{
    public static void print_2D_Array(int[][] matrix)
    {
        for(int i=0; i<matrix.length; i++)
        {
            for(int j=0; j<matrix[0].length; j++)
            {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static boolean search_element_2D_Array(int matrix[][],int key)
    {
        for(int i=0; i<matrix.length; i++)
        {
            for(int j=0; j<matrix[0].length; j++)
            {
                if(key==matrix[i][j]) {
                    System.out.println("Element to be found is at cell (" + i + "," + j + ")");
                    return true;
                }
            }
        }
        System.out.println("Element not found ");
        return false;
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the rows");
        int r=sc.nextInt();
        System.out.println("Enter the columns");
        int c=sc.nextInt();
        System.out.println("Enter the element to be searched");
        int key=sc.nextInt();
        int matrix[][] =new int[r][c];
        System.out.println("Enter the elements:-");
        for(int i=0; i<r; i++)
        {
            for(int j=0; j<c; j++)
            {
                matrix[i][j]=sc.nextInt();
            }
        }
        print_2D_Array(matrix);
        boolean res=search_element_2D_Array(matrix, key);

    }
}

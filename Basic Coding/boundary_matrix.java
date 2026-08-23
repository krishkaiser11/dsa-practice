import java.util.*;
public class boundary_matrix
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of row");
        int r=sc.nextInt();
        System.out.println("Enter the number of columns");
        int c=sc.nextInt();
        int[][] a =new int[r][c];
        System.out.println("Enter the elements of the matrix");
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        int sum=0;
        for(int i=0;i<r;i++) {
            for (int j = 0; j < c; j++) {
                if (i == 0 || j == 0 || i == (r - 1) || j == (c - 1))
                {
                    sum = sum + a[i][j];
                }
            }
        }
        System.out.println("Sum of Boundary elements="+sum);
    }
}

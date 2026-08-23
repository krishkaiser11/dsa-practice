import java.util.*;
public class Diagonal_Sum
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the rows");
        int r=sc.nextInt();
        System.out.println("Enter the columns");
        int c=sc.nextInt();
        int matrix[][] =new int[r][c];
        System.out.println("Enter the elements:-");
        for(int i=0; i<r; i++)
        {
            for(int j=0; j<c; j++)
            {
                matrix[i][j]=sc.nextInt();
            }
        }

        //Brute Force Approach (O(n2))
//        int sum=0;
//        for(int i=0; i<r; i++)
//        {
//            for(int j=0; j<c; j++)
//            {
//                //sum of elements of the primary diagonal
//                if(i==j)
//                {
//                    sum+=matrix[i][j];
//                }
//                //sum of elements of the secondary diagonal
//                else if(i+j==r-1)
//                {
//                    sum+=matrix[i][j];
//                }
//            }
//        }
//        System.out.println("Sum="+sum);

        //Optimized Approach
        int sum=0;
        for(int i=0; i< matrix.length; i++)
        {
            //PD
            sum+=matrix[i][i];
            //SD
            if(i!=matrix.length-1-i) {
                sum += matrix[i][matrix.length - 1 - i];
            }
        }
        System.out.println("Sum="+sum);
    }
}

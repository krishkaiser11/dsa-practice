import java.util.*;
public class Inverted_Rotated_Half_Pyramid
{
    public static void inverted_rotated_half_pyramid(int n)
    {
        //line
        for(int i=1;i<=n;i++)
        {
            //spaces
            for(int j=1;j<=n-i;j++)
            {
                System.out.print("  ");
            }
            //stars
            for(int k=1;k<=i;k++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of lines");
        int n=sc.nextInt();
        inverted_rotated_half_pyramid(n);
    }
}

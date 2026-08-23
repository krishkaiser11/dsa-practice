import java.util.*;
public class Inverted_Half_Pyramid_Numbers
{
    public static void inverted_half_pyramid_numbers(int n)
    {
        //line
        for(int i=1;i<=n;i++)
        {
            //number
            for(int j=1;j<=n-i+1;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of lines");
        int n=sc.nextInt();
        inverted_half_pyramid_numbers(n);
    }
}

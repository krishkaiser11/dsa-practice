import java.util.*;
public class Function_Q1
{
    public static int computeavg(int a,int b,int c)
    {
        int avgsum=(a+b+c)/3;
        return avgsum;

    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the three numbers ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int avg=computeavg(a,b,c);
        System.out.println("Average of three numbers = "+avg);
    }
}

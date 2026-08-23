import java.util.*;
public class sum_n_natural_numbers
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n,sum=0;
        n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            sum=sum+i;
        }
        System.out.println("Sum of "+n+" natural numbers="+sum);
    }
}

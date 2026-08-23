import java.util.Scanner;
public class Binomial_Coefficient
{
    public static int factorial(int n)
    {
            int f=1;
            for(int i=1;i<=n;i++)
            {
                f=f*i;
            }
            return f;
    }
    public static int binCoeff(int n,int r)
    {
        int n_fact=factorial(n);
        int r_fact=factorial(r);
        int n_r_fact=factorial(n-r);
        int BC=n_fact/(r_fact*n_r_fact);
        return BC;
    }
    public static void main(String[] args)
    {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the value of n ");
            int n=sc.nextInt();
            System.out.println("Enter the value of r");
            int r=sc.nextInt();
            int result=binCoeff(n,r);
            System.out.println("Binomial Coefficient is ="+result);
    }
}


import java.util.*;
public class Check_Prime
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        if (n <= 1) {
            System.out.println(n + " is not a Prime Number.");
        }
        else if(n==2)
        {
            System.out.println("n is prime");
        }
        else
        {
            boolean isPrime=true;
            for(int i=2;i<=Math.sqrt(n);i++)
            {
                if (n % i == 0)
                {
                    isPrime = false;
                    break;
                }
            }
            if(isPrime)
            {
                System.out.println(n + " is a Prime Number.");
            }
            else
            {
                System.out.println(n+ " is not a Prime Number");
            }
        }
    }
}



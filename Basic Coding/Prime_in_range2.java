import java.util.*;
public class Prime_in_range2
{
    public static boolean isPrime(int n)
    {
        if(n<=1) return false;
        if(n==2) return true;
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
            return true;
        }
        else
        {
            return false;
        }
    }

    public static void printPrimes(int a, int b)
    {
        System.out.println("Prime Number are :");
        for (int i = a; i <= b; i++)
        {
            boolean result=isPrime(i);
            if(result)
            {
                System.out.println(i);;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range to print prime numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        printPrimes(a, b);

    }
}

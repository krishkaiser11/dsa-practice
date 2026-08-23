import java.util.*;
public class Decimal_to_Binary
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Decimal Number");
        int n=sc.nextInt();
        int pow=0;
        int bin=0;
        while(n>0)
        {
            int r=n % 2;
            bin=bin+(r*(int)Math.pow(10,pow));
            n=n/2;
            pow++;
        }
        System.out.println("Decimal Number = " + bin);

    }
}

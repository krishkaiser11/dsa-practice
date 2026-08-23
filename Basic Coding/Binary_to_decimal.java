import java.util.*;
public class Binary_to_decimal
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Binary Number");
        int n=sc.nextInt();
        int dec=0,pow=0;
        while(n>0)
        {
            int ld=n % 10;
            dec=dec+(ld*(int)Math.pow(2,pow));
            n=n/10;
            pow=pow+1;
        }
        System.out.println("Decimal Number = "+ dec);
    }
}

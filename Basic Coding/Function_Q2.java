import java.util.*;
public class Function_Q2
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number");
        int n=sc.nextInt();
        boolean k=isEven(n);
        if(k==true)
        {
            System.out.println("The Number is Even");
        }
        else
        {
            System.out.println("The Number is Odd");
        }
    }
    public static boolean isEven(int n)
    {
        if(n%2==0)
        {
            return true;
        }
        return false;
    }
}

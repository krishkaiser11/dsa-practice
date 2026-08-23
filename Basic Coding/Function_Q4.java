import java.util.Scanner;

public class Function_Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number:\n");
        int a = sc.nextInt();
        System.out.println("Enter the second number \n");
        int b = sc.nextInt();
        int min = minimum(a, b);
        System.out.println("Minimum Number is :" + min);
        int max = maximum(a, b);
        System.out.println("Maximum Number is :" + max);
        int sqrt = square(a);
        System.out.println("Square of the Number is :" + sqrt);
        int pow = power(a, b);
        System.out.println("Result is :" + pow);
        int avg = average(a, b);
        System.out.println("Average of two number is :" + avg);
        int pos = positive(b);
        System.out.println("Positive value of the number is :" + pos);
    }
    public static int minimum(int a,int b)
    {
        return Math.min(a,b);
    }
    public static int maximum(int a,int b)
    {
        return Math.max(a,b);
    }
    public static int square(int a)
    {
        return (int)Math.sqrt(a);
    }
    public static int power(int a,int b)
    {
        return (int)Math.pow(a,b);
    }
    public static int average(int a,int b)
    {
        return (a+b)/2;
    }
    public static int positive(int b)
    {
        return Math.abs(b);
    }

}


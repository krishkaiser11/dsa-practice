import java.util.*;
public class Clear_Last_ith_bits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        System.out.println("Enter the position till which we will clear the bits ");
        int i=sc.nextInt();
        int bitmask=(~0)<<i;
        System.out.println(n & bitmask);
    }
}

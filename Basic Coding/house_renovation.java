import java.util.*;
public class house_renovation
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number of House");
        int n=sc.nextInt();
        System.out.println("Enter the House Numbers");
        int[] a;
        a = new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("House to be Renovated:");
        for(int i=0;i<n;i++) {
            if (a[i] % 2 == 0) {
                System.out.println(a[i]);
            }
        }
        System.out.println("House Not to be Renovated:");
        for(int i=0;i<n;i++) {
            if ((a[i] % 2) != 0) {
                System.out.println(a[i]);
            }
        }
    }
}

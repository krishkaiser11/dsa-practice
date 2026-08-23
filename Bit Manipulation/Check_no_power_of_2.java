import java.util.*;
public class Check_no_power_of_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        if((n&(n-1))==0) {
            System.out.println(n+" is power of 2.");
        } else {
            System.out.println(n+" is not power of 2.");
        }
    }
}

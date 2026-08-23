import java.util.*;
public class Check_Odd_Even {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number ");
        int n=sc.nextInt();
        int bitmask=1;
        if((n & bitmask)==0){
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}

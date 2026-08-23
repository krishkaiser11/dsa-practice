import java.util.*;
public class Get_ith_bit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        System.out.println("Enter the position");
        int i=sc.nextInt();
        int bitmask=1<<i;
        if((n&bitmask)==0){
            System.out.println(0);
        } else {
            System.out.println(1);
        }
    }
}

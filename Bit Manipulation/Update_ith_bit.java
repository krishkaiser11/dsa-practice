import java.util.*;
public class Update_ith_bit{
    public static int clearIthBit(int n,int i){
        int bitmask=~(1<<i);
        return (n&bitmask);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        System.out.println("Enter the position to update the bit ");
        int i=sc.nextInt();
        System.out.println("Enter the new bit to clear or set");
        int nb=sc.nextInt();
        int number=clearIthBit(n,i);
        int bitmask=nb<<i;
        System.out.println(number|bitmask);
    }
}
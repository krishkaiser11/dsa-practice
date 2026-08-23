import java.util.*;
public class Function_Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number :");
        int n = sc.nextInt();
        int res = digitisation(n);
        System.out.println("Sum of Digits of the number is :" + res);
        sc.close();
    }

    public static int digitisation(int no) {
        int sum = 0;
        while (no > 0) {
            int r = no % 10;
            sum += r;
            no /= 10;
        }
        return sum;
    }
}

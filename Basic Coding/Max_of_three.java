import java.util.*;

public class Max_of_three {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        sc.close(); // It’s good practice to close the Scanner when done

        if (a >= b && a >= c) {
            System.out.println("Max is " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Max is " + b);
        } else {
            System.out.println("Max is " + c);
        }
    }
}

import java.util.*;

public class    Prime_in_range {

    // Function to print prime numbers in a range
    public static void printPrimes(int a, int b) {
        for (int i = a; i <= b; i++) {
            if (i <= 1) {
                continue; // Numbers less than or equal to 1 are not prime
            } else if (i == 2) {
                System.out.println(i + " is prime");
            } else {
                boolean isPrime = true;
                for (int j = 2; j <= Math.sqrt(i); j++) {  // Check divisibility up to sqrt(i)
                    if (i % j == 0) {
                        isPrime = false;
                        break;  // If divisible, it's not prime
                    }
                }
                if (isPrime) {
                    System.out.println(i + " is prime");
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range to print prime numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Prime numbers between " + a + " and " + b + " are:");
        printPrimes(a, b);
    }
}

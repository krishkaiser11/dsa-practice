import java.util.*;

public class Check_StringPalin {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.next();

        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                System.out.println("String is not a palindrome.");
                return; // Exit if not a palindrome
            }
        }

        System.out.println("String is a palindrome."); // Executed only if the loop completes
        sc.close();
    }
}
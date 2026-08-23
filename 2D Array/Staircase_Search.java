import java.util.*;

public class Staircase_Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows");
        int r = sc.nextInt();
        System.out.println("Enter the columns");
        int c = sc.nextInt();

        if (r <= 0 || c <= 0) {
            System.out.println("Invalid matrix dimensions.");
            return;
        }

        int matrix[][] = new int[r][c];
        System.out.println("Enter the element to be searched");
        int key = sc.nextInt();
        System.out.println("Enter the elements:-");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        int row = 0, col = matrix[0].length - 1;
        boolean found = false;
        while (row < matrix.length && col >= 0) {
            if (key == matrix[row][col]) {
                System.out.println("Found the key at (" + row + "," + col + ")");
                found = true;
                break; // Exit the loop when found
            } else if (key > matrix[row][col]) {
                row++; // Move bottom
            } else {
                col--; // Move left
            }
        }
        if (!found) {
            System.out.println("Key not found");
        }
    }
}
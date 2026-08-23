import java.util.*;
public class Linear_Search {
    public static int linear_search(int numbers[],int key) {
        for (int i=0;i<numbers.length;i++)
        {
            if(numbers[i]==key)
            {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n=sc.nextInt();
        int numbers[]=new int[n];
        System.out.println("Enter the key to be searched");
        int key=sc.nextInt();
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<n;i++)
        {
            numbers[i]=sc.nextInt();
        }
        int index=linear_search(numbers,key);
        if(index==-1)
        {
            System.out.println("Key not found in the array");
        }
        else
        {
            System.out.println("Key found at index="+index);
        }
    }
}

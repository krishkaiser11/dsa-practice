import java.util.*;
public class Largest
{
    public static int getLargest(int numbers[])
    {
        int largest = Integer.MIN_VALUE; //-infinity
        int smallest = Integer.MAX_VALUE;

        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i]>largest)
            {
                largest=numbers[i];
            }
            if(numbers[i]<smallest)
            {
                smallest=numbers[i];
            }
        }
        System.out.println("Smallest Value is:"+smallest);
        return largest;

    }

    public static void main(String[] args) {
        int numbers[]={2,4,5,3,8,6,9};
        System.out.println("Largest Value is:"+ getLargest(numbers));
    }
}

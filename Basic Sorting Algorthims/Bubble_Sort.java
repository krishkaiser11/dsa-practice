import java.util.*;
public class Bubble_Sort
{
    public static void bubbleSort(int[] arr)
    {
        int n=arr.length;
//        int swap=0;
        for(int turn=0; turn<n-1; turn++)
        {
            for(int j=0;j<n-1-turn; j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
//                    swap++;
                }
            }
        }
//        System.out.println("No. of swaps=" + swap);
    }
    public static void printArr(int[] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.print (arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args)
    {
        int arr[]={5,4,1,3,2};
//        int arr[]={1,2,3,4,5};
        System.out.println("Unsorted Array:");
        printArr(arr);
        bubbleSort(arr);
        System.out.println("Sorted Array:");
        printArr(arr);

    }
}

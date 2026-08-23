
public class Sub_Array
{
    public static void subArray(int numbers[])
    {
        int i,j,k,totalsubarrays=0;
        for(i=0; i<numbers.length; i++)
        {
            for(j=i; j<numbers.length; j++)
            {
                for (k=i; k<=j; k++)//print
                {
                    System.out.print(" "+numbers[k]+" " ); //subarray
                }
                totalsubarrays++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total subarrays = "+ totalsubarrays);
    }
    public static void main(String[] args)
    {
        int numbers[]={2,4,6,8,10};
        subArray(numbers);

    }
}


public class Max_Subarray_Sum
{
    public static void maxSubArray(int numbers[])
    {
        int i,j,k,MaxSum=Integer.MIN_VALUE,currSum=0;
        for(i=0; i<numbers.length; i++)
        {
            for(j=i; j<numbers.length; j++)
            {
                currSum=0;
                for (k=i; k<=j; k++)//print
                {
                    currSum=currSum+numbers[k];//sum of subarray
                }
                System.out.println("Sum = "+ currSum);
                if(currSum > MaxSum)
                {
                    MaxSum=currSum;
                }
            }
            System.out.println();
        }
        System.out.println("Maximum Sum = " + MaxSum);
    }
    public static void main(String[] args)
    {
        int numbers[]={2,4,6,8,10};
        maxSubArray(numbers);

    }
}

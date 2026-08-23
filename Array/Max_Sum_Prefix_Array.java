public class Max_Sum_Prefix_Array
{
    public static void SumPrefixArray(int numbers[])
    {
        int i,j,currSum=0,maxSum=Integer.MIN_VALUE;
        int prefixArr[]=new int[numbers.length];
        prefixArr[0]=numbers[0];
        //calculate prefix array
        for (i=1; i<numbers.length; i++)
        {
            prefixArr[i]=prefixArr[i-1] + numbers[i];
        }
        for(i=0; i<numbers.length; i++)
        {
            int start=i;
            for(j=i; j<numbers.length; j++)
            {
                int end=j;

                currSum=start==0 ? prefixArr[end] : prefixArr[end]-prefixArr[start-1];
                if(currSum > maxSum)
                {
                    maxSum=currSum;
                }
            }
        }
        System.out.println("Max sum = "+ maxSum);
    }

    public static void main(String[] args) {
        int numbers[]={1,-2,6,-1,3};
        SumPrefixArray(numbers);
    }
}

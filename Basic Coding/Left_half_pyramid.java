public class Left_half_pyramid
{
    public static void main(String[] args)
    {
        int n=4;
        for(int i=1;i<=n;i++)
        {
            for(int j=n-1;j>=i;j--)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
// Another Method
//public class Left_half_pyramid
//{
//    public static void main(String[] args)
//    {
//        int n=4;
//        for(int i=1;i<=n;i++)
//        {
//            for (int s = 1; s <= n-i; s++) {
//                System.out.print(" ");
//            }
//            for(int k=1;k<=i;k++)
//            {
//                System.out.print("*");
//            }
//
//            System.out.println();
//        }
//    }
//}
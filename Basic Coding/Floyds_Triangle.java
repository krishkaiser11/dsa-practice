import java.util.*;
public class Floyds_Triangle
{
        public static void floyds_triangle(int n)
        {
            //line
            int counter=1;
            for(int i=1;i<=n;i++)
            {
                //how many times will counter be printed
                for(int j=1;j<=i;j++)
                {
                    System.out.print(counter+" ");
                    counter++;
                }

                System.out.println();
            }
        }

        public static void main(String[] args)
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the number of lines");
            int n=sc.nextInt();
            floyds_triangle(n);
        }
    }

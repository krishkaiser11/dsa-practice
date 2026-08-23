

import java.util.*;
public class Solid_Rhombus
{
    public static void solid_rhombus(int n)
        {
            //line
            for(int i=1;i<=n;i++)
            {
               for(int j=1;j<=n-i;j++)
               {
                   System.out.print("  ");
               }
               for(int j=1;j<=n;j++)
               {
                   System.out.print("* ");
               }
                System.out.println();
            }
        }

        public static void main(String[] args)
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the number of lines");
            int n=sc.nextInt();
            solid_rhombus(n);
        }
    }


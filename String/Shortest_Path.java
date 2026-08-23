import java.util.*;
public class Shortest_Path
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Path ");
        String path=sc.next();
        int x=0,y=0;
        for (int i=0; i<path.length(); i++)
        {
            char dir=path.charAt(i);
            //North
            if(dir=='N')
            {
                y++;
            }
            //South
            else if(dir=='S')
            {
                y--;
            }
            //East
            else if(dir=='E')
            {
                x++;
            }
            //West
            else
            {
                x--;
            }
        }
        int X2=x*x;
        int Y2=y*y;
        float shortest_path=(float)Math.sqrt(X2+Y2);
        System.out.println("Shortest Path:- "+shortest_path);

    }
}

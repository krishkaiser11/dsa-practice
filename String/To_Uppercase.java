import java.util.*;
public class To_Uppercase
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str=sc.nextLine();
        StringBuilder sb=new StringBuilder("");
        //to convert the first letter to uppercase
        char ch=Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for(int i=1; i<str.length(); i++)
        {
            if(str.charAt(i)==' ' && i+1<str.length())
            {
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else
            {
                sb.append(str.charAt(i));
            }
        }
        System.out.println(sb.toString());
    }
}
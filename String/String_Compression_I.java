import java.util.*;
public class String_Compression_I
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String: -");
        String str = sc.next();
        String newStr="";
        for(int i=0; i<str.length(); i++)
        {
            Integer count = 1;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1))
            {
                count++;
                i++;
            }
            newStr += str.charAt(i);
            if (count > 1) {
                newStr += count.toString();
            }
        }
        System.out.println(newStr);
    }
}

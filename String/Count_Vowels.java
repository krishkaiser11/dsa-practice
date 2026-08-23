import java.util.*;
public class Count_Vowels
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String :-");
        String str=sc.nextLine();
        int count=0;
        for(int i=0; i<str.length(); i++)
        {
            char ch=str.charAt(i);
            if(Character.isLowerCase(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    count += 1;
                }
            }
        }
        System.out.println("Count="+count );
    }
}

import java.util.concurrent.atomic.AtomicInteger;

public class inverted_pattern_10_2
{
        public static void main(String[] args)
        {
            int line,star;
            int n=4;
            for (line = 1; line <= n; line++)
            {
                for (star = 1; star <= n-line+1; star++)
                {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
}

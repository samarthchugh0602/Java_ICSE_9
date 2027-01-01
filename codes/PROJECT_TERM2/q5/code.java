
import java.util.*;
class Factorial
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        int n, i;
        long f = 1;

        System.out.println("Enter a number:");
        n = sc.nextInt();

        for(i = 1; i <= n; i++)
        {
            f = f * i;
        }

        System.out.println(n + "! = " + f);
    }
}

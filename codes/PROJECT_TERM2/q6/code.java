
import java.util.*;
class Prime
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        int n, i, c = 0;

        System.out.println("Enter a number:");
        n = sc.nextInt();

        for(i = 1; i <= n; i++)
        {
            if(n % i == 0)
                c++;
        }

        if(c == 2)
            System.out.println("Prime Number");
        else
            System.out.println("Not a Prime Number");
    }
}

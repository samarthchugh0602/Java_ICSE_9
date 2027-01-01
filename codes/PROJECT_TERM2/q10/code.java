
import java.util.*;
class Palindrome
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        int n, t, d, rev = 0;

        System.out.println("Enter a number:");
        n = sc.nextInt();

        t = n;

        while(t > 0)
        {
            d = t % 10;
            rev = rev * 10 + d;
            t = t / 10;
        }

        if(rev == n && n >= 0)
            System.out.println("Palindrome Number");
        else
            System.out.println("Not a Palindrome Number");
    }
}

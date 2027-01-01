
import java.util.*;
class Armstrong
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        int n, t, d, s = 0;

        System.out.println("Enter a number:");
        n = sc.nextInt();

        t = n;

        while(t > 0)
        {
            d = t % 10;
            s = s + d * d * d;
            t = t / 10;
        }

        if(s == n && n >= 0)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not an Armstrong Number");
    }
}

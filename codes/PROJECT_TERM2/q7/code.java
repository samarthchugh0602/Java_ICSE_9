
import java.util.*;
class Perfect
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        int n, i, s = 0;

        System.out.println("Enter a number:");
        n = sc.nextInt();

        for(i = 1; i < n; i++)
        {
            if(n % i == 0)
                s = s + i;
        }

        if(s == n && n > 0)
            System.out.println("Perfect Number");
        else
            System.out.println("Not a Perfect Number");
    }
}

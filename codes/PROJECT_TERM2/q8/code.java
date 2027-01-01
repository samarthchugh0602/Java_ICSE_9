
import java.util.*;
class HCFLCM
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        int a, b, i, h = 1, l;

        System.out.println("Enter two numbers:");
        a = sc.nextInt();
        b = sc.nextInt();

        for(i = 1; i <= a && i <= b; i++)
        {
            if(a % i == 0 && b % i == 0)
                h = i;
        }

        l = (a * b) / h;

        System.out.println("HCF = " + h);
        System.out.println("LCM = " + l);
    }
}

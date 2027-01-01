
import java.util.*;
class Discount
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        double a, r, d, p;

        System.out.println("Enter purchase amount:");
        a = sc.nextDouble();

        if(a >= 10000)
            r = 10;
        else if(a >= 5000)
            r = 8;
        else if(a >= 2000)
            r = 5;
        else
            r = 0;

        d = a * r / 100;
        p = a - d;

        System.out.println("Discount Amount = " + d);
        System.out.println("Payable Amount = " + p);
    }
}

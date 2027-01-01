
import java.util.*;
class ElectricityBill
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        int u;
        double b;

        System.out.println("Enter units consumed:");
        u = sc.nextInt();

        if(u <= 80)
            b = u * 10;
        else if(u <= 180)
            b = 80 * 10 + (u - 80) * 12;
        else
            b = 80 * 10 + 100 * 12 + (u - 180) * 15;

        System.out.println("Electricity Bill = Rs. " + b);
    }
}

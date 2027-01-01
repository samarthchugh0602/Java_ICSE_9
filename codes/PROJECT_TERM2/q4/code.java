
import java.util.*;
class Table
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        int n, i;

        System.out.println("Enter a number:");
        n = sc.nextInt();

        for(i = 1; i <= 12; i++)
        {
            System.out.println(n + "x" + i + "=" + (n * i));
        }
    }
}

import java.util.Scanner;
public class BuzzTen
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        for(int i = 1; i<=10; i++)
        {
            System.out.println("enter a positive number");
            int a = sc.nextInt();
            if (a%10==7 || a%7==0)
            {
                System.out.println("BUZZ");
                count++;
            }
            else
            {
                System.out.println("Not BUZZ");
            }
        }
        System.out.println("Total Buzz: "+count);
    }
}

import java.util.*;
public class Pallindrome{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = 0;
        int rev = 0;
        int n1 = n;
        while(n!=0){
            d = n%10;
            rev = rev*10+d;
            n/=10;
        }
        if(n1==rev){
            System.out.println("Pallindrome!");
        }
        else{
            System.out.println("Not a Pallindrome :(");
        }
    }
}

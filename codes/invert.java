import java.util.*;
public class invert{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int d = 0;
        int a = sc.nextInt();
        while(a!=0){
            d = a%10;
            System.out.print(d);
            a/=10;
        }
    }
}

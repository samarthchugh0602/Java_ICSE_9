import java.util.*;
public class OddReverser{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = 0;
        while(n!=0){
            d=n%10;
            if(d%2!=0){
                System.out.print(d);
            }
            n/=10;
        }
    }
}

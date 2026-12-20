import java.util.*;
public class spt{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = 0;
        int p = 1;
        int c = 0;
        int x = 0;
        while(n!=0){
            x=n%10;
            s+=x;
            p*=x;
            c++;
            n/=n;
        }
        System.out.println("Sum: "+s);
        System.out.println("Product: "+p);
        System.out.println("Number of digits: "+c);
    }
}

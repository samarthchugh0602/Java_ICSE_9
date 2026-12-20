import java.util.*;
public class Amg{
    public static void main(){
        System.out.println("Enter a integer and find out if its an amstrong number or not");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = 0; int n1 = n;
        int s = 0;
        while(n>0){
            d = n%10;
            s += (int)Math.pow(d,3);
            n/=10;
        }
        if(n1==s){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}

import java.util.*;
public class FourNumberThing{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int s=0;
        int status = 0; // 0 is false and 1 is true (bolean can also be used here)
        int f = 0;
        int l = 0;
        int d = 0;
        double avg = 0.0;
        int n = sc.nextInt();
        if(n>999&&n<10000){
            status = 1;
        }
        if(status==1){ // if condition of 4 digit positive number is fullfilled
            l=n%10;
            f=n/1000;
            s = f+l;
            avg = s/2.0;
            System.out.println("Sum: "+s);
            System.out.println("Avg: "+avg);
            System.out.println("First number is "+f+" and last number is "+l);
        }
        if(status!=1) // if false then
        {
            System.out.println("Invalid input");
        }
}
}

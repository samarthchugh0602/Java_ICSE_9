import java.util.*;
public class circle{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        for(int i = 1; i<=10; i++){
            System.out.println("Enter radius");
            double r = sc.nextDouble();
            double area = (3.14)*(Math.pow(r,2));
            double c = 2*3.14*r;
            System.out.println("Area: "+area);
            System.out.println("Circumference: "+c);
        }
    }
}

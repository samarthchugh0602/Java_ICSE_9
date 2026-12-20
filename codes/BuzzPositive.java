import java.util.*;
public class BuzzPositive{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a>=1){
            if(a%7==0 || a%10 == 7){
                System.out.println("BUZZ NUMBER");
            }
            else{
                System.out.println("NOT A BUZZ NUMBER");
            }
        }
        else{
            System.out.println("Invalid Input - Input must be integer and positive");
        }
    }
}

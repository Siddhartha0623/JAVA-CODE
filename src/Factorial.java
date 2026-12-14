import java.util.*;
public class Factorial{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        int factorial=1;
       if(n<0) {
           System.out.println("Factorial is not calculate for negative numbers");
       }else {
           for (int i = 1; i <= n; i++) {
               factorial = factorial * i;
           }
           System.out.println("factorial of " + n + " is " + factorial);
       }
       sc.close();
    }
}
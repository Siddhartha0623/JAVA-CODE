import java.util.*;

public class Function3 {
    public static int calculateMultiply(int a, int b) {
      //  int multiply = a * b;
      //  return multiply;
        return a * b;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

     //   int multiply = calculateMultiply(a, b);

        System.out.println("The multiply of two numbers is " + calculateMultiply(a,b));

    }
}
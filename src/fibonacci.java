import java.util.*;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of terms: ");
        int n = sc.nextInt();

        int firstNumber = 0;
        int secondNumber = 1;

        System.out.println("Fibonacci series: ");

        for(int i = 1; i <= n; i++){
            System.out.println(firstNumber + " ");
            int nextTerm = firstNumber + secondNumber;
            firstNumber = secondNumber;
            secondNumber = nextTerm;
        }

        sc.close();
    }
}
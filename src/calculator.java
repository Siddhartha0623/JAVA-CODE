import java.util.*;
public class calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the first number a");
        double a = input.nextDouble();
        System.out.println("Please enter the second number b");
        double b = input.nextDouble();
        System.out.println("\nSelect an operation");
        System.out.println("1: +(Addition)");
        System.out.println("2: -(Subtraction)");
        System.out.println("3: *(Multiplication)");
        System.out.println("4: /(Division)");
        System.out.println("5: %(Modulus)");
        System.out.println("Choise:");
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Result: "+(a+b));
                break;
                case 2:
                    System.out.println("Result: "+(a-b));
                    break;
                    case 3:
                        System.out.println("Result: "+(a*b));
                        break;
                        case 4:
                            if(b!=0){
                                System.out.println("Result: "+(a/b));
                            }else{
                                System.out.println("Error: cannot divide by zero");
                            }
                            break;
                            case 5:
                                if(b!=0){
                                    System.out.println("Result: "+(a%b));
                                }else{
                                    System.out.println("Error: Cannot calculate modulo with zero.");
                                }
                                break;
                                default:
                                    System.out.println("Invalid choice");
        }
    }
}
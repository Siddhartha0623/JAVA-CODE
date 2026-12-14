import java.util.*;
public class Array4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the matrix");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int numbers[][]= new int [rows][cols];
        System.out.println("Enter the elements of the matrix");
        for(int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                numbers[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the valu of the x");
        int x =sc.nextInt();
        for(int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                if(numbers[i][j]==x){
                    System.out.println("x is found at location ( "+i+","+j+")");
                }
            }
        }
    }
}
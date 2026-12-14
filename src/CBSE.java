import java.util.*;
public class CBSE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of subject");
        int n = sc.nextInt();
        int total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter subject name: ");
            String name = sc.next();
            System.out.println("Enter marks of subject " + i + ": ");
            int Marks = sc.nextInt();
            total +=  Marks;
        }
        int maxMarks = n * 100;
        double percent = (double) total / (n * 100) * 100;
        System.out.println("Total marks: " + total + "/" + maxMarks);
        System.out.println("Percent of marks: " + percent + "% ");
        sc.close();


    }
}

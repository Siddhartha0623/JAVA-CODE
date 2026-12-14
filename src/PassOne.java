import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class PassOne{
    public static void main(String[] args) {
        String label, opcode, operand;
        int locctr = 1000;
        try {
            Scanner sc = new Scanner(new File("input.txt"));
            System.out.println("LOCCTR\tLABEL\tOPCODE\tOPERAND");
            while (sc.hasNext()) {
                label = sc.next();
                opcode = sc.next();
                operand = sc.next();
                System.out.println(locctr + "\t" + label + "\t" + opcode + "\t" + operand);
                locctr += 3;
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("input.txt file not found.");
        }
    }
}
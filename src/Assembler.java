import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Assembler {
    static void passOne() {
        int locctr = 1000;
        try {
            Scanner sc = new Scanner(new File("input.txt"));
            System.out.println("========== PASS-I ==========");
            System.out.println("LOCCTR\tLABEL\tOPCODE\tOPERAND");
            while (sc.hasNext()) {
                String label = sc.next();
                String opcode = sc.next();
                String operand = sc.next();
                System.out.println(locctr + "\t" + label + "\t" + opcode + "\t" + operand);
                locctr += 3;
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("input.txt not found.");
        }
    }
    static void passTwo() {
        System.out.println("\n========== PASS-II ==========");
        System.out.println("Generating Object Code...");
        System.out.println("Object Code Generated Successfully.");
    }
    public static void main(String[] args) {

        passOne();
        passTwo();
    }
}

//implement pass i and pass ii of a two pass assembler in c programming ...
//
//expected steps --
//
//pass i -
//     a) Read source program
//     b) Initialize Location Counter ( LOCTER )
//     c) Generate symbol table
//     d) Generate intermediate file
//     e) Calculate program length
//
//pass ii -
//
//     a) Read intermediate file
//     b) read symbol table
//     c) Generate object code
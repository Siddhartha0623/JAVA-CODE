import java.util.*;
public class bit {
    public static void main(String[] args) {
        //       int n=5;
//        int pos =1;
//        int pos1=2;
//        int bitMask1=1<<pos1;
//        int bitMask=2<<pos;
////        if((bitMask & n)==0){
////            System.out.println("bit was zero");
////        } else{
////            System.out.println("bit was one");
////        }
//     int newNumber = bitMask|n;
//        System.out.println(newNumber);
//        int notbitMask=~(bitMask1);
//        int  newNumber1=notbitMask & n;
//        System.out.println(newNumber1);
        Scanner sc = new Scanner(System.in);
        int oper = sc.nextInt();
// oper =1 : set oper=0:clear
        int n = 5;//1010 then 0111=7
        int pos = 1;
        int bitMask = 1 << pos;
        if (oper == 1) {
            //ste operation
            int newNumber = bitMask | n;
            System.out.println(newNumber);
        } else {
            //clear
            int newbitMask = ~(bitMask);
            int newNumber = newbitMask & n;
            System.out.println(newNumber);

        }
    }
}


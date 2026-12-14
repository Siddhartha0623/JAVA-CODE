import java.util.*;

public class Strings {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Siddhartha");
        System.out.println(sb);
        //char at index 0
        System.out.println(sb.charAt(3));
        //set char at index
        sb.setCharAt(3,'a');
        System.out.println(sb);
        //detele char
        sb.delete(3,5);
        System.out.println(sb);
        sb.append("k");
        System.out.println(sb);
        System.out.println(sb.length());
        //input=hello output=olleh
        for(int i =0;i<sb.length()/2;i++){
            int front=i;
            int back=sb.length()-1-i;//ex 5-1-0
            char frontChar=sb.charAt(front);
            char backChar=sb.charAt(back);
            sb.setCharAt(front,backChar);
            sb.setCharAt(back,frontChar);

        }
        System.out.println(sb);

    }
}

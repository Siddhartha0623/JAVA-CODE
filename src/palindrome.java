import java.util.*;
class palindrome{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");

        int n=sc.nextInt();
        int orginal=n;
        int reverse=0;
        while(n>0) {
            reverse = reverse * 10 + n % 10;
            n = n / 10;
        }
            if(reverse==orginal){
                System.out.println("It is a palindrome");
            } else{
                System.out.println("It is not a palindrome");
            }
        sc.close();

    }
}
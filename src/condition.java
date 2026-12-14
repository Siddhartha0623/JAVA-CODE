

import java.util.*;
class condition {
    public  static void main(String args[]){
        Scanner sc= new Scanner(System.in);
           int button=sc.nextInt();
          // if(button==1){
            //   System.out.println("Hello");
           //}else if(button==2){
             //  System.out.println("Namoste");
           //}else if(button==3){
             //  System.out.println("Hiiii");
           //}else{
             //  System.out.println("Invalid");
        switch(button){
            case 1:
                System.out.println("Hello");
                break;
                case 2:
                    System.out.println("Namoste");
                    break;
                    case 3:
                        System.out.println("Hiii");
                        break;
                        default:
                            System.out.println("Invalid choice");
           }
    }
}
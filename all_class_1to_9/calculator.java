import java.util.*;

public class calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two number:-");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Enter your choice:-");
        int choice=sc.nextInt();



        /*  *** MENU ***
        1.ADDITION
        2.SUBSTRACTION
        3.MULTIPLICATION
        4.DIVISION
        */

        switch(choice){
            case 1:
            System.out.println(a+b);
            break;
            case 2:
            System.out.println(a-b);
            break;
            case 3:
            System.out.println(a*b);  
            break;  
       
            case 4:
            System.out.println(a/b);
            break;
    
            default:
            System.out.println("Invalide choice");    
    
        }




        sc.close();
    }
}

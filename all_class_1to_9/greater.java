import java.util.*;

public class greater {

    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);  
    System.out.println("Enter value for a:- ");
    int a=sc.nextInt();
    System.out.println("Enter value for b:-");
    int b=sc.nextInt();
        if(a == b){
            System.out.println("Value is equal");
        }
        else if(a>b){
            System.out.println("A is greater");
        }
        else {
            System.out.println("A is lesser");
        }


    sc.close();
    }
}
//make a function to multiply 2 number and return the product
import java.util.*;

public class multiply_function {
    public static int calculateproduct(int a,int b){
        return a*b;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two number:-");
       int a=sc.nextInt();
       int b=sc.nextInt();
       
       System.out.println("product of two number is:- "+ calculateproduct(a,b));
        sc.close();
    }
}

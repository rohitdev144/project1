//function name 
import java.util.Scanner;



public class function_name {
    public static void printmyname(String name){
        System.out.println(name);
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name:-");
        String name =sc.next();

        printmyname(name);
        sc.close();
    }
}


    
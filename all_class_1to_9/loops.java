import java.util.*;

public class loops {

    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number to print table:-");
      int n=sc.nextInt();  
        //for loop
        //for(int i=0;i<=10;i++){
        //    System.out.println(i);
        //}

        //while loop
        //int i=0;
        //while(i<=10){
        //    System.out.println(i);
        //    i++;
        //}
        
        //do_while loop
        //int i=0;
        //do{
        //    System.out.println(i);
        //    i++;
        //}while(i<=10);

        for(int i=1;i<=10;i++){
            System.out.println(i*n);
            
        }
        
    sc.close();
    }
}
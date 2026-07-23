import java.util.*;

public class pattern_01 
{

    public static void main(String[] args) {
        //int n=4;
        //int m=5;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your rows:-");
        int n=sc.nextInt();
        System.out.print("Enter your colums:-");
        int m=sc.nextInt();

       for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                System.out.print("*");
            }
            System.out.println();
        }
            
      sc.close();  
    }
}
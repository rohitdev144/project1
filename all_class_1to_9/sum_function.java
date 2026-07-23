import java.util.*;

public class sum_function {
    public static int calculatesum(int a,int b){
        int sum =a + b;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter two number:-");
        int a=sc.nextInt();
        int b=sc.nextInt();

        int sum = calculatesum(a,b);
        System.out.println("sum of 2 no. is :"+sum);
        sc.close();
    }
}

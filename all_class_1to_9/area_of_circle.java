import java.util.*;

public class area_of_circle {

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        //input
        System.out.println("Enter the radius of circle=");
        double radius=sc.nextDouble();

        //calculation
        double area=Math.PI*radius*radius;
        double circumference=2*Math.PI*radius;

        System.out.println("Area of circle:-"+area);
        System.out.println("Circumference of circle :-"+circumference);


        sc.close();
    }
}

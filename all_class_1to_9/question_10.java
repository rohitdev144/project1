// *****1.average  ****

//import java.util.*;
//
//
//public class average {
//    public static double printaverage(int a,int b,int c){
//        return (a+b+c)/3;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter three number:-");
//        int a=sc.nextInt();
//        int b=sc.nextInt();
//        int c=sc.nextInt();
//
//        double result=printaverage(a, b, c);
//        System.out.println("average="+result);
//        
//        sc.close();
//    
//    }
//}

// *** 2.sum of all odd no ***


//import java.util.*;
//public class question_10 {
//    public static int sumofodd(int n){
//        int sum=0;
//        for(int i=1;i<=n;i++){
//            if(i%2 !=0){
//                sum=sum+i;
//            }
//        }
//        return sum;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter the value of n:- ");
//        int n=sc.nextInt();
//        int result=sumofodd(n);
//        System.out.println("Sum of odd mumber:-"+result);
//
//
//        sc.close();
//    }
//}

//*** 3 greater of 2 number***

//import java.util.*;
//public class question_10 {
//    public static int greater(int a,int b){
//        if(a>b){
//            System.out.println("A is greater ");//insted of this we write return a;
//        }
//        else{
//            System.out.println("B is greater");////insted of this we write return b;
//        }
//        return a&b;
//        
//    } 
//
//
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter two number:-");
//        int a=sc.nextInt();
//        int b=sc.nextInt();
//        int result=greater(a, b);
//        System.out.println("Greater value is "+result);
//      
//
//        sc.close();
//    }
//}


//*** 4.radius ***

//import java.util.*;
//
//public class question_10 {
//    public static double circumference(double radius){
//        
//        return 2*Math.PI*radius;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter the radius of circle:-");
//        double radius=sc.nextDouble();
//        double result=circumference(radius);
//        System.out.println("circumference="+result);
//        sc.close();
//    }
//}


//*** 5.age for vote ***


//import java.util.*;
//public class question_10 {
//
//    public static int vote(int age){
//        if(age>=18){
//            System.out.println("Your are eligible");
//        }else{
//            System.out.println("Your are eligible");
//        }
//        return age;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter your age:-");
//        int age=sc.nextInt();
//        int result=vote(age);
//
//        System.out.println("vote"+result);
//        sc.close();
//    }
//}


// ***6.infinite loop ***


//public class question_10 {
//
//    public static void main(String[] args) {
//        
//        do{
//            System.out.println(("this loop will run forever"));
//        }while(true);
//    
//    }
//}

// *** 7.count pos,neg,zero ***

//import java.util.*;
//
//public class question_10 {
//
//    public static void main(String[] args) {
//        Scanner sc =new Scanner(System.in);
//
//        int num;
//        int positive=0,negative=0,zero=0;
//        char choice;
//
//        do{
//            System.out.println("Enter a number:-");
//            num=sc.nextInt();
//
//            if(num>0){
//                positive++;
//            }
//
//            else if(num<0){
//                negative++;
//            }
//
//            else
//            {
//                zero++;
//            }
//
//            System.out.println("Do you want to continue? (y/n)");
//            choice=sc.next().charAt(0);
//
//        }while(choice=='y' || choice=='Y');
//
//        System.out.println("\nResult:-");
//        System.out.println("Positive Number:-"+positive);
//        System.out.println("Nagative Number:-"+negative);
//        System.out.println("zero:-"+zero);
//
//        sc.close();
//    }
//}

//  *** 8.power ***

// import java.util.*;
// public class question_10 {
// 
    // public static int power(int x,int n){
        // int result=1;
// 
        // for(int i=1;i<=n;i++){
            // result=result*x;
        // }
// 
        // return 0;
    // }
    // public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
// 
        // sc.close();
    // }
// }
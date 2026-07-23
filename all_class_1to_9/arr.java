//import java.util.*;
//
//public class arr {
//
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.print("Enter the number of element:-");
//        int size=sc.nextInt();
//        int numbers[]=new int[size];
//
//        //input
//        for(int i=0;i<size;i++){
//            numbers[i]=sc.nextInt();
//        }
//
//
//         System.out.print("Enter the element to search:-");
//
//        int x=sc.nextInt();
//
//        //output
//       
//        for(int i=0;i<numbers.length;i++){
//            if(numbers[i]==x){
//                System.out.println("x found at index:"+i);
//                break;
//            }
//            
//        }
//
//
//        sc.close();
//    }
//}

import java.util.*;

public class arr {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number for name:-");
        int size=sc.nextInt();
        String names[]=new String[size];

        //input 
        for(int i=0;i<size;i++){
            names[i]=sc.next();
        }

        //output
        for(int i=0;i<names.length;i++){
            System.out.println("name "+(i+1)+" is "+names[i]);
        }

        sc.close();
    }
}
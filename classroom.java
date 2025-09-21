// // // import java.util.Scanner;
// // // public class classroom {

// // //     static int fabo(int n){
// // //         if(n<=1){
// // //             return n;
// // //         }
// // //         return (fabo(n-2) + fabo(n-1));
// // //     }
// // //     public static void main(String[] args) {
// // //     	Scanner sc = new Scanner(System.in);
// // //     	System.out.println("Enter the number: ");
// // //     	int size = sc.nextInt();
// // //         System.out.println("fibonacci series "+ fabo(size));
// // //         sc.close();
// // //     }
// // // }

// // import java.util.Scanner;
// // public class classroom{
// //     public static void main(String[] args) {
// //         Scanner sc = new Scanner(System.in);
// //         System.out.println("Enter the String 1: ");
// //         String s1 = sc.nextLine();
// //         System.out.println("Enter the String2: ");
// //         String s2 = sc.nextLine();
// //         int a = s1.length();
// //         int b = s2.length();
// //         boolean c;
// //         if (a == b){
// //             for (int i = 0; i < a; i++){
// //                 for(int j = a-1; j > 0; j--){

// //                 }
// //             }
// //         }
// //     }
// // }

// import java.util.Arrays;
// import java.util.Scanner;

// public class classroom {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number: ");
//         String s = sc.next();
//         char[] c = s.toCharArray();
//         int sum = 0;
//         int digitChar = s.length();
//         for(int i = 0; i<c.length;i++){
//             int digit = Character.getNumericValue(c[i]);
//             sum+= Math.pow(digit,digitChar);
//         }
//         String rsum = Integer.toString(sum);
//         char[] rc = rsum.toCharArray();
//         if(Arrays.equals(c,rc)){
//             System.out.println("It is an Armstrong number");
//         } else{
//             System.out.println("It is not an Armstrong number");
//         }
//         sc.close();
//     }
// }

import java.util.*;
public class classroom {
    public static int gcdExtended (int a, int b, int x, int y){
        if (a == 0){
            x = 0;
            y = 1;
            return b;
        }
        int x1 = 1, y1 = 1;
        int gcd = gcdExtended(b % a, a, x1, y1);
        x = y1 - (b/a) * x1;
        y = x1;
        return gcd;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Divident: ");
        int a = sc.nextInt();
        System.out.print("Enter the Divisor: ");
        int b = sc.nextInt();
        int x = 1, y = 1;
        int g = gcdExtended(a, b, x, y);
        System.out.print("GCD is "+ g);
        sc.close();
    }
}
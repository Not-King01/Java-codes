// import java.util.Scanner;

// public class new2 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter your input: ");
//         String a = sc.nextLine();        
//         System.out.println(
//             "You input is: "+a
//         );
//         sc.close();
//     }
// }

//import java.io.*;
import java.util.Scanner;
public class new2 {
    public static boolean Palindrome(int N){
        String s = Integer.toString(N);
        int i = 0; int j = s.length()-1;
        while (i<j) {
            if (s.charAt(i) != s.charAt(j)){
            return false;
        }
        i++;j--;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the integer to be converted and check whether it is palindrome or not:");
        int a = sc.nextInt();
        boolean b = Palindrome(a);
        if (b == true){
            System.out.print("It is palindrome");
        }
        else{
            System.out.print("It is not palindrome");
        }
        sc.close();
    }
}

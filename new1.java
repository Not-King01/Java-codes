// public class new1{
//     public static void main(String[] args) {
//         int  num = 1;
//         while (num < 5) {
//             if (num==4){
//                 break;
//             }
//             System.out.println(num);
//             num++;
//         }
//     }
// }

// Arrays - use for each loop for iterating through arrays!
// public class new1{
//     public static void main(String[] args) {
//         // int[] numArr = new int[5];
//         // numArr[0] = 10;
//         // numArr[1] = 20;
//         // numArr[2] = 30;
//         // numArr[3] = 40;
//         // numArr[4] = 50;
//         // System.out.println("The first element of array is " + numArr[0]);
//         // System.out.println("The total elements in array are as follows:");
//         // for (int i : numArr){
//         //     System.err.println(i);
         
//             double a = 295.04;
 
//             int  b = 300;
 
//             byte c = (byte) a;
 
//             byte d = (byte) b;
 
//             System.out.println(c + " "  + d);
 
        
 
    
//         }
    
// }
import java.util.Scanner;
public class new1{
	public static void main(String[] args){
		int balance = 0;
		Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("Enter the process 1.Withdraw 2.Deposit 3.Show balance 4.Exit: ");
            int a = sc.nextInt();        
            if (a == 1){
                System.out.print("Enter the amount to be withdrawn: ");
                int b = sc.nextInt();
                balance -= b;
                System.out.print("Now your current balance is "+balance+"\n");
            }else if(a == 2){
                System.out.print("Enter the amount to be deposited: ");
                int c = sc.nextInt();
                balance += c;
                System.out.print("Now your current balance is "+balance+"\n");
            }else if(a == 3){
                System.out.print("Now your current balance is "+balance+"\n");
            }else if(a == 4){
                System.out.println("Exiting the program");
                break;
            }else{
                System.out.print("Enter a valid integer!!"+"\n");
            }            
        }sc.close();        
    }    
}
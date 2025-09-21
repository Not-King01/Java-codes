import java.util.Scanner;
public class value {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a number: ");
        int a = sc.nextInt();
        if (a == 0){
            System.out.println("Input value: "+a);
            System.out.println("Zero");
        }
        else if(a > 0) {
            System.out.println("Input value: "+a);
            System.out.println("Positive");
            if (a > 1000000){
                System.out.println("Large");
            }
        }
        else{
            System.out.println("Input value: "+a);
            System.out.println("Negative");
            if (a < 1){
                System.out.println("Small");
            }
        }
        sc.close();
    }
}

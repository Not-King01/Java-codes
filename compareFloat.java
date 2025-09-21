import java.util.Scanner;
public class compareFloat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of float 1: ");
        float a = sc.nextFloat();
        System.out.print("Enter the value of float 2: ");
        float b = sc.nextFloat();
        if (Math.round(a * 1000) == Math.round(b * 1000)){
            System.out.println("They are same");
        }else{
            System.out.println("They are different");
        }
        sc.close();
    }
}

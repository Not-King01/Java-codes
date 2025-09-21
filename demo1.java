import java.util.*;
class arithmeticOperation {
    public int add(int a, int b){
        return a+b;
    }
    public int sub(int a, int b){
        return a-b;
    }
    public int mul(int a, int b){
        return a*b;
    }
    public int div(int a, int b){
        if (b!=0){
            return (a/b);
        }else{
            System.out.println("Divison by zero is not allowed");
            return 0;
        } 
    }
    public int mod(int a, int b){
        return a%b;
    }
    public static void main(String[] args) {
        
    }
    
}
public class demo1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
    }
}
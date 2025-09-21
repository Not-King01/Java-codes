import java.util.Scanner;
import java.text.DateFormatSymbols;

public class dayInMonth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input a month number: ");
        int month = scanner.nextInt();
        System.out.print("Input a year: ");
        int year = scanner.nextInt();

        int days = 0;
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                days = 31;
                break;
            case 4: case 6: case 9: case 11:
                days = 30;
                break;
            case 2:
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    days = 29;  
                } else {
                    days = 28;
                }
                break;
            default:
                System.out.println("Invalid month! Please enter a number between 1 and 12.");
                System.exit(1);
        }

        String monthName = new DateFormatSymbols().getMonths()[month - 1];
        System.out.println(monthName + " " + year + " has " + days + " days");
        scanner.close();
    }
}

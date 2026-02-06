import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int days;
        int points = 0;
        while (true) {
            System.out.println("");
            System.out.print("Введите год: ");
            int year = scanner.nextInt();
            System.out.print("Введите количество дней: ");
            int userDays = scanner.nextInt();

            if (year%400==0) {
                days = 366;
            } else if (year % 100 == 0) {
                days = 365;
            } else if (year%4==0) {
                days = 366;
            } else {
                days = 365;
            }

           if (days == userDays) {
               System.out.println("Верно!");
               points ++;
           } else {
               System.out.println("");
               if (year<2026) {
                   System.out.println("Неправильно! В " + year + " году было " + days + " дней.");
               } else if (year>2026) {
                   System.out.println("Неправильно! В " + year + " году будет " + days + " дней.");
               } else {
                   System.out.println("Неправильно! В " + year + " году " + days + " дней.");
               }
               break;
           }
        }

        System.out.println("");
        System.out.println("Набрано очков: " + points);
    }
}
import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give the first number:");
        int number1 = scanner.nextInt();
        System.out.println("Give the second number:");
        int number2 = scanner.nextInt();
        System.out.println("Give the third number:");
        int number3 = scanner.nextInt();

        System.out.println("The average is " + (double) (number1 + number2 + number3)/3);

        scanner.close();
    }
}

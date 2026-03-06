import java.util.Scanner;

public class LargerNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give the first number:");
        int number1 = scanner.nextInt();

        System.out.println("Give the second number:");
        int number2 = scanner.nextInt();

        if (number1 > number2) {
            System.out.println("Greater number is: " + number1);
        } else if (number1 < number2) {
            System.out.println("Greater number is: " + number2);
        } else {
            System.out.println("The numbers are equal!");
        }

        scanner.close();
    }
}

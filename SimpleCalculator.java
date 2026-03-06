import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("---- Menu Driven Calculator ----");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.print("Enter your choice: ");
        int choice=scanner.nextInt();

        System.out.println("Enter first number: ");
        double firstNumber = scanner.nextDouble();

        System.out.println("Enter second number: ");
        double secondNumber = scanner.nextDouble();


        switch (choice) {
            case 1:
                System.out.println("result = " + (firstNumber + secondNumber));
                break;
            case 2:
                System.out.println("result = " + (firstNumber - secondNumber));
                break;
            case 3:
                System.out.println("result = " + (firstNumber * secondNumber));
                break;
            case 4:
                if (secondNumber != 0) {
                    System.out.println("result = " + (firstNumber / secondNumber));
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                    scanner.close();
                    return;
                }
                break;
            default:
                System.out.println("Invalid operation!");
                scanner.close();
                return;
        }
        scanner.close();
    }
}   
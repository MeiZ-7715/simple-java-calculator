import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Simple Calculator");
        System.out.println("-----------------");
        
        while (true) {
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();
            
            System.out.print("Enter an operator (+, -, *, /) or 'q' to quit: ");
            char operator = scanner.next().charAt(0);
            
            if (operator == 'q' || operator == 'Q') {
                System.out.println("Goodbye!");
                break;
            }
            
            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();
            
            double result;
            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero!");
                        continue;
                    }
                    result = num1 / num2;
                    break;
                default:
                    System.out.println("Invalid operator!");
                    continue;
            }
            System.out.println("Result: " + result);
            System.out.println();
        }
        scanner.close();
    }
}
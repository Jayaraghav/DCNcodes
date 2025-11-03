import java.rmi.Naming;
import java.util.Scanner;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            Calculator calculator = (Calculator) Naming.lookup("rmi://localhost:1099/CalculatorService");
            
            System.out.println("Connected to Calculator Service");
            System.out.println("================================");
            
            Scanner scanner = new Scanner(System.in);
            
            while (true) {
                System.out.println("\nCalculator Menu:");
                System.out.println("1. Addition");
                System.out.println("2. Subtraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                
                int choice = scanner.nextInt();
                
                if (choice == 5) {
                    System.out.println("Exiting...");
                    break;
                }
                
                System.out.print("Enter first number: ");
                int num1 = scanner.nextInt();
                
                System.out.print("Enter second number: ");
                int num2 = scanner.nextInt();
                
                switch (choice) {
                    case 1:
                        int sum = calculator.add(num1, num2);
                        System.out.println("Result: " + num1 + " + " + num2 + " = " + sum);
                        break;
                    case 2:
                        int diff = calculator.subtract(num1, num2);
                        System.out.println("Result: " + num1 + " - " + num2 + " = " + diff);
                        break;
                    case 3:
                        int product = calculator.multiply(num1, num2);
                        System.out.println("Result: " + num1 + " * " + num2 + " = " + product);
                        break;
                    case 4:
                        double quotient = calculator.divide(num1, num2);
                        System.out.println("Result: " + num1 + " / " + num2 + " = " + quotient);
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
            
            scanner.close();
            
        } catch (Exception e) {
            System.err.println("Client exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
import java.util.Scanner;

public class Calculator{
    
    public static double add(double a, double b){
        return a + b;
    }
    public static double substract(double a, double b){
        return a - b;
    }
    public static double multiply(double a, double b){
        return a * b;
    }
    public static double divide(double a, double b){
        if(b==0){
            System.out.println("Division by zero is not allowed");
            return 0;
        }
        return a / b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("---JAVA CONSOLE CALCULATOR---");

        while (isRunning) {

            System.out.println("\n Select Operation");
            System.out.println("1. Addition (+)");
            System.out.println("2. Substraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit");

            System.out.println("Select Your Operation (1-5):");
            int choice = sc.nextInt();

            if(choice == 5){
                isRunning = false;
                System.out.println("Exiting Calculator");
                break;
            }

            System.out.println("Enter First Nummber:");
            double num1 = sc.nextDouble();

            System.out.println("Enter Second Number");
            double num2 = sc.nextDouble();

            double result = 0;

            switch (choice) {
                case 1:
                    result = add(num1, num2);
                    System.out.println("Result:" +result);
                    break;
            
                case 2:
                    result = substract(num1, num2);
                    System.out.println("Result:" +result);
                    break;
                case 3:
                    result = multiply(num1, num2);
                    System.out.println("Result:" +result);
                    break;
                case 4:
                    result = divide(num1, num2);
                    System.out.println("Result:" +result);
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            
        }
        sc.close();
    }
}
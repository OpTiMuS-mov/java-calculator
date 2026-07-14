import java.util.Scanner;

public class Calculator {

    static double add(double a, double b)      { return a + b; }
    static double subtract(double a, double b) { return a - b; }
    static double multiply(double a, double b) { return a * b; }
    static double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Division by zero!");
        return a / b;
    }
    static double power(double a, double b)    { return Math.pow(a, b); }
    static double modulus(double a, double b) {
        if (b == 0) throw new ArithmeticException("Division by zero!");
        return a % b;
    }

    static String format(double value) {
        return (value == (long) value) ? String.valueOf((long) value)
                                       : String.valueOf(value);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("          JAVA CALCULATOR");
        System.out.println("========================================");
        System.out.println("Operations:");
        System.out.println("  1. Addition       (+)");
        System.out.println("  2. Subtraction    (-)");
        System.out.println("  3. Multiplication (*)");
        System.out.println("  4. Division       (/)");
        System.out.println("  5. Power          (^)");
        System.out.println("  6. Modulus        (%)");
        System.out.println("  0. Exit");
        System.out.println("========================================");

        String[] symbols = {"", "+", "-", "*", "/", "^", "%"};

        while (true) {
            System.out.print("\nSelect operation (0 to exit): ");
            String choice = sc.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            }

            if (!choice.matches("[1-6]")) {
                System.out.println("Invalid choice. Please try again.");
                continue;
            }

            double a, b;
            try {
                System.out.print("Enter first number : ");
                a = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Enter second number: ");
                b = Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values.");
                continue;
            }

            int op = Integer.parseInt(choice);
            double result;
            try {
                switch (op) {
                    case 1:
                        result = add(a, b);
                        break;
                    case 2:
                        result = subtract(a, b);
                        break;
                    case 3:
                        result = multiply(a, b);
                        break;
                    case 4:
                        result = divide(a, b);
                        break;
                    case 5:
                        result = power(a, b);
                        break;
                    case 6:
                        result = modulus(a, b);
                        break;
                    default:
                        throw new IllegalStateException();
                }
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
                continue;
            }

            System.out.printf("Result: %s %s %s = %s%n",
                format(a), symbols[op], format(b), format(result));
        }

        sc.close();
    }
}
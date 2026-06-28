import java.util.Scanner;

public class Calc {
    private Scanner scanner;

    public Calc(Scanner scanner) {
        this.scanner = scanner;
    }

    public void calc() {
        System.out.println("What you want to do? (+ to add, - to subtract, * to multiply, / to divide");
        String operation = scanner.nextLine();
        checker(operation);    
    }


    private void checker(String operation) {
            System.out.println("Enter first number");
            double a = scanner.nextDouble();
            System.out.println("Enter second number");
            double b = scanner.nextDouble();
            double res = 0;
            switch (operation) {
                case "+":
                    res = add(a, b);
                    break;
                case "-":
                    res = subtract(a, b);
                    break;
                case "*":
                    res = multiply(a, b);
                    break;
                case "/":
                    res = divide(a, b);
                    break;
                default:
                    System.out.println("Invalid operation");
                    return;
            }
            printRes(res);
        }
        

    protected double add(double a, double b) {
        return a + b;
    }

    protected double subtract(double a, double b) {
        return a - b;
    }

    protected double multiply(double a, double b) {
        return a * b;
    }

    protected double divide(double a, double b) {
        if( b == 0) {
            System.out.println("Cant divide on zero");
            return Double.NaN;
        }
        return a /b;
    }
    

    private void printRes(double res) {
        System.out.println("Result: " + res);
    }
}
    

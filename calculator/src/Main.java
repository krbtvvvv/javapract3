import java.util.InputMismatchException;
import java.util.Scanner;

// 1. Головний клас (має збігатися з назвою файлу Main.java)
public class Main {

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Калькулятор ===");
        System.out.println("Доступні операції: +, -, *, /, sqrt (квадратний корінь)");
        try {
            System.out.print("Введіть перше число: ");
            double num1 = scanner.nextDouble();
            System.out.print("Введіть операцію (+, -, *, /, sqrt): ");
            String operation = scanner.next();
            double result = 0;
            boolean operationPerformed = false;

            if (operation.equals("sqrt")) {
                // Для sqrt потрібен тільки один параметр
                result = calc.sqrt(num1);
                operationPerformed = true;
            } else {
                System.out.print("Введіть друге число: ");
                double num2 = scanner.nextDouble();
                switch (operation) {
                    case "+":
                        result = calc.add(num1, num2);
                        operationPerformed = true;
                        break;
                    case "-":
                        result = calc.subtract(num1, num2);
                        operationPerformed = true;
                        break;
                    case "*":
                        result = calc.multiply(num1, num2);
                        operationPerformed = true;
                        break;
                    case "/":
                        result = calc.divide(num1, num2);
                        operationPerformed = true;
                        break;
                    default:
                        System.out.println("Помилка: Невідома операція!");
                }
            }
            if (operationPerformed) {
                System.out.println("Результат: " + result);
            }
        } catch (InputMismatchException e) {
            System.out.println("Помилка введення: Будь ласка, введіть число.");
        } catch (ArithmeticException e) {
            System.out.println("Математична помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Помилка вхідних даних: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Сталася непередбачена помилка: " + e.getMessage());
        } finally {
            System.out.println("--- Завершення обробки запиту ---");
            scanner.close();
        }
    }
}

// 2. Клас Calculator (не може бути public, бо він не в окремому файлі)
class Calculator {
    public double add(double a, double b) { return a + b; }
    public double subtract(double a, double b) { return a - b; }
    public double multiply(double a, double b) { return a * b; }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль неможливе!");
        }
        return a / b;
    }

    public double sqrt(double a) throws InvalidInputException {
        if (a < 0) {
            throw new InvalidInputException("Неможливо обчислити корінь з від'ємного числа: " + a);
        }
        return Math.sqrt(a);
    }
}

// 3. Власне виключення (теж не може бути public)
class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

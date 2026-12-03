import java.util.InputMismatchException;
import java.util.Scanner;

// Головний клас: введення даних та обробка помилок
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

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CalculatorWithHistory {

    // Список для хранения истории вычислений
    private final List<String> history = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        CalculatorWithHistory calculator = new CalculatorWithHistory();
        calculator.run();
    }

    // Главный цикл программы
    public void run() {
        System.out.println("=================================");
        System.out.println("   Добро пожаловать в Калькулятор");
        System.out.println("=================================");

        boolean isRunning = true;
        while (isRunning) {
            printMenu();
            int choice = getIntInput("Выберите действие: ");

            switch (choice) {
                case 1:
                    performCalculation();
                    break;
                case 2:
                    showHistory();
                    break;
                case 3:
                    clearHistory();
                    break;
                case 0:
                    System.out.println("Спасибо за использование калькулятора. До свидания!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Неверный ввод. Пожалуйста, выберите пункт от 0 до 3.\n");
            }
        }
        scanner.close();
    }

    // Выполнение математической операции
    private void performCalculation() {
        System.out.println("\n--- Новый расчет ---");
        double num1 = getDoubleInput("Введите первое число: ");
        String operator = getValidOperator();
        double num2 = getDoubleInput("Введите второе число: ");

        double result = 0;
        boolean isValid = true;

        // Вычисление результата
        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    System.out.println("Ошибка: Деление на ноль невозможно!\n");
                    isValid = false;
                } else {
                    result = num1 / num2;
                }
                break;
        }

        // Если операция прошла успешно, сохраняем в историю и выводим результат
        if (isValid) {
            String historyEntry = formatNumber(num1) + " " + operator + " " + formatNumber(num2) + " = " + formatNumber(result);
            history.add(historyEntry);

            System.out.println("Результат: " + historyEntry + "\n");
        }
    }

    // Вывод истории
    private void showHistory() {
        System.out.println("\n--- История вычислений ---");
        if (history.isEmpty()) {
            System.out.println("История пуста.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.println((i + 1) + ". " + history.get(i));
            }
        }
        System.out.println("--------------------------\n");
    }

    // Очистка истории
    private void clearHistory() {
        history.clear();
        System.out.println("История успешно очищена.\n");
    }

    // Вывод меню
    private void printMenu() {
        System.out.println("1. Выполнить вычисление");
        System.out.println("2. Показать историю");
        System.out.println("3. Очистить историю");
        System.out.println("0. Выход");
    }

    // --- Вспомогательные методы для безопасного ввода ---

    private int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: Пожалуйста, введите целое число.");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                // Заменяем запятую на точку для удобства ввода дробных чисел
                String input = scanner.nextLine().replace(",", ".");
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: Пожалуйста, введите корректное число.");
            }
        }
    }

    private String getValidOperator() {
        while (true) {
            System.out.print("Введите оператор (+, -, *, /): ");
            String op = scanner.nextLine().trim();
            if (op.equals("+") || op.equals("-") || op.equals("*") || op.equals("/")) {
                return op;
            }
            System.out.println("Ошибка: Неверный оператор. Используйте +, -, * или /.");
        }
    }

    // Форматирование числа (убирает .0 у целых чисел для красивого вывода)
    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.format("%d", (long) number);
        } else {
            return String.format("%s", number);
        }
    }
}
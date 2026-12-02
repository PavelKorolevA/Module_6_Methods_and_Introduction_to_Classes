package middle.task.one;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Какое арифметическое действие хотите выполнить?");
        String inputVariable = scanner.nextLine();
        System.out.println("Введите первое число: ");
        int a = scanner.nextInt();
        System.out.println("Введите второе число: ");
        int b = scanner.nextInt();

        switch (inputVariable) {
            case "+" -> ArithmeticOperations.addition(a, b);
            case "-" -> ArithmeticOperations.subtraction(a, b);
            case "*" -> ArithmeticOperations.multiplication(a, b);
            case "/" -> ArithmeticOperations.division(a, b);
            default -> System.out.println("Вы ввели неверное действие");
        }
    }
}

package ru.shkd.lab.expression_calculator;

import java.util.Scanner;

/**
 * Консольное приложение для работы с {@link ExpressionCalculator}.
 * Пользователь вводит выражения, программа вычисляет результат.
 */

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpressionCalculator calc = new ExpressionCalculator();

        System.out.println("Калькулятор выражений (exit для выхода)");
        System.out.println("Операции: +, -, *, /, ^");
        System.out.println("Функции: sin, cos, tan, sqrt, log, abs, exp, floor, ceil");

        while (true) {
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) break;
            if (input.isEmpty()) continue;

            try {
                double res = calc.calculate(input);
                System.out.printf("Результат: %.4f%n", res);
            } catch (IllegalArgumentException e) {
                System.err.println("Ошибка: " + e.getMessage());
            }
        }
        sc.close();
    }
}